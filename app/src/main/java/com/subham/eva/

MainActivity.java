package com.subham.eva;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.speech.tts.TextToSpeech;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Locale;

public class MainActivity extends Activity {
    TextToSpeech tts; TextView tv;
    protected void onCreate(Bundle b){
        super.onCreate(b);
        LinearLayout l=new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(60,120,60,60);
        tv=new TextView(this); tv.setTextSize(24);
        tv.setText("Ami Eva. Nicher button chepe bolo.");
        Button btn=new Button(this); btn.setText("Eva, shono");
        btn.setOnClickListener(v->listen());
        l.addView(tv); l.addView(btn); setContentView(l);
        tts=new TextToSpeech(this,s->{ if(s==TextToSpeech.SUCCESS) tts.setLanguage(new Locale("bn","IN")); });
    }
    void listen(){
        Intent i=new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        i.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        i.putExtra(RecognizerIntent.EXTRA_LANGUAGE,"bn-IN");
        startActivityForResult(i,1);
    }
    void say(String s){ tv.setText(s); tts.speak(s,TextToSpeech.QUEUE_FLUSH,null,null); }
    void openApp(String p,String name){
        Intent i=getPackageManager().getLaunchIntentForPackage(p);
        if(i!=null){ say(name+" khulchi"); startActivity(i); }
        else say(name+" phone e nai");
    }
    protected void onActivityResult(int r,int c,Intent d){
        super.onActivityResult(r,c,d);
        if(r==1&&c==RESULT_OK&&d!=null){
            ArrayList<String> a=d.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
            String s=a.get(0).toLowerCase(); tv.setText("Tumi bolle: "+s);
            if(s.contains("youtube")) openApp("com.google.android.youtube","YouTube");
            else if(s.contains("whatsapp")) openApp("com.whatsapp","WhatsApp");
            else if(s.contains("camera")) openApp("com.sec.android.app.camera","Camera");
            else if(s.contains("hello")||s.contains("hi")) say("Hello Subham, ami Eva. Bolo ki korte hobe?");
            else say("Bujhlam: "+s+". Eta ami ekhono shikhini, joldi shikhbo.");
        }
    }
}
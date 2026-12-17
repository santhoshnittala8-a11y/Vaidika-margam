package com.vaidikamargam.app;

import android.app.Activity;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.view.Gravity;
import android.graphics.Color;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.parseColor("#FFF7E8"));
        layout.setPadding(64, 64, 64, 64);

        TextView title = new TextView(this);
        title.setText(R.string.app_name);
        title.setTextSize(30);
        title.setTextColor(Color.parseColor("#7A3E00"));
        title.setGravity(Gravity.CENTER);

        TextView welcome = new TextView(this);
        welcome.setText(R.string.welcome_message);
        welcome.setTextSize(18);
        welcome.setTextColor(Color.parseColor("#4A321E"));
        welcome.setGravity(Gravity.CENTER);
        welcome.setPadding(0, 32, 0, 0);

        layout.addView(title);
        layout.addView(welcome);
        setContentView(layout);
    }
}

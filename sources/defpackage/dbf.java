package defpackage;

import android.graphics.PorterDuff;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public abstract class dbf {
    public static hu4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        boolean z3;
        hu4 hu4Var = a;
        if (hu4Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                ?? frameLayout = new FrameLayout(launchActivity);
                frameLayout.r = new cu4(frameLayout, (byte) 2);
                frameLayout.I = new ArrayList();
                fu4 fu4Var = new fu4(frameLayout);
                frameLayout.e = launchActivity.getSharedPreferences("floating_debug", 0);
                frameLayout.J = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                lo4 lo4Var = new lo4(launchActivity, fu4Var);
                ((GestureDetector) lo4Var.b).setIsLongpressEnabled(false);
                wga wgaVar = new wga(frameLayout, launchActivity, lo4Var, (byte) 15);
                frameLayout.a = wgaVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(2131231042);
                n9c.s(imageView, l8c.I9, null, PorterDuff.Mode.SRC_IN);
                wgaVar.addView(imageView);
                wgaVar.setVisibility(8);
                frameLayout.addView(wgaVar, mgf.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                frameLayout.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                frameLayout.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(xo6.M0(2131751569, null));
                textView.setTypeface(cn.o());
                textView.setPadding(cn.M(24.0f), cn.M(19.0f), cn.M(24.0f), cn.M(19.0f));
                linearLayout.addView(textView, mgf.o(-1, -2));
                uo9 uo9Var = new uo9(launchActivity, null);
                frameLayout.H = uo9Var;
                uo9Var.setLayoutManager(new di6());
                uo9Var.setAdapter(new ta2((hu4) frameLayout, launchActivity));
                uo9Var.setOnItemClickListener(new ep4(frameLayout, (byte) 2));
                linearLayout.addView(uo9Var, mgf.l(1.0f, -1, 0));
                frameLayout.addView(linearLayout, mgf.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout.d();
                frameLayout.setFitsSystemWindows(true);
                frameLayout.setWillNotDraw(false);
                a = frameLayout;
                launchActivity.y0.addView((View) frameLayout, new FrameLayout.LayoutParams(-1, -1));
                hu4 hu4Var2 = a;
                hu4Var2.a.setVisibility(0);
                g9b g9bVar = new g9b(new tt4(0.0f));
                g9bVar.m = ds1.k(1000.0f, 750.0f, 0.75f);
                g9bVar.b(new a40(hu4Var2, (byte) 4));
                g9bVar.h();
            } else {
                hu4Var.getClass();
                launchActivity.y0.removeView(a);
                a = null;
            }
            if (z2) {
                yxa.t1 = z;
                yxa.z();
            }
        }
    }
}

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
public abstract class sre {
    public static kn4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        boolean z3;
        kn4 kn4Var = a;
        if (kn4Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                ?? frameLayout = new FrameLayout(launchActivity);
                frameLayout.r = new fn4(frameLayout, (byte) 3);
                frameLayout.F = new ArrayList();
                in4 in4Var = new in4(frameLayout);
                frameLayout.e = launchActivity.getSharedPreferences("floating_debug", 0);
                frameLayout.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                tq3 tq3Var = new tq3(launchActivity, in4Var);
                ((GestureDetector) tq3Var.a).setIsLongpressEnabled(false);
                rt rtVar = new rt(frameLayout, launchActivity, tq3Var, (byte) 14);
                frameLayout.a = rtVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(2131231041);
                aub.s(imageView, ctb.O9, null, PorterDuff.Mode.SRC_IN);
                rtVar.addView(imageView);
                rtVar.setVisibility(8);
                frameLayout.addView(rtVar, uxe.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                frameLayout.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                frameLayout.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(ve6.M0(2131751603, null));
                textView.setTypeface(gl.o());
                textView.setPadding(gl.M(24.0f), gl.M(19.0f), gl.M(24.0f), gl.M(19.0f));
                linearLayout.addView(textView, uxe.o(-1, -2));
                tb9 tb9Var = new tb9(launchActivity, null);
                frameLayout.E = tb9Var;
                tb9Var.setLayoutManager(new b86());
                tb9Var.setAdapter(new c30((kn4) frameLayout, launchActivity));
                tb9Var.setOnItemClickListener(new bj4(frameLayout, (byte) 1));
                linearLayout.addView(tb9Var, uxe.l(1.0f, -1, 0));
                frameLayout.addView(linearLayout, uxe.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout.d();
                frameLayout.setFitsSystemWindows(true);
                frameLayout.setWillNotDraw(false);
                a = frameLayout;
                launchActivity.v0.addView((View) frameLayout, new FrameLayout.LayoutParams(-1, -1));
                kn4 kn4Var2 = a;
                kn4Var2.a.setVisibility(0);
                tua tuaVar = new tua(new wm4(0.0f));
                tuaVar.m = pp1.j(1000.0f, 750.0f, 0.75f);
                tuaVar.b(new s10(kn4Var2, (byte) 4));
                tuaVar.h();
            } else {
                kn4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                vja.t1 = z;
                vja.x();
            }
        }
    }
}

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
public abstract class tre {
    public static jn4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        boolean z3;
        jn4 jn4Var = a;
        if (jn4Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                ?? frameLayout = new FrameLayout(launchActivity);
                frameLayout.r = new en4(frameLayout, (byte) 3);
                frameLayout.F = new ArrayList();
                hn4 hn4Var = new hn4(frameLayout);
                frameLayout.e = launchActivity.getSharedPreferences("floating_debug", 0);
                frameLayout.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                sq3 sq3Var = new sq3(launchActivity, hn4Var);
                ((GestureDetector) sq3Var.a).setIsLongpressEnabled(false);
                rt rtVar = new rt(frameLayout, launchActivity, sq3Var, (byte) 14);
                frameLayout.a = rtVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(2131231041);
                cub.s(imageView, etb.O9, null, PorterDuff.Mode.SRC_IN);
                rtVar.addView(imageView);
                rtVar.setVisibility(8);
                frameLayout.addView(rtVar, vxe.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                frameLayout.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                frameLayout.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(ue6.M0(2131751603, null));
                textView.setTypeface(gl.o());
                textView.setPadding(gl.M(24.0f), gl.M(19.0f), gl.M(24.0f), gl.M(19.0f));
                linearLayout.addView(textView, vxe.o(-1, -2));
                ub9 ub9Var = new ub9(launchActivity, null);
                frameLayout.E = ub9Var;
                ub9Var.setLayoutManager(new a86());
                ub9Var.setAdapter(new c30((jn4) frameLayout, launchActivity));
                ub9Var.setOnItemClickListener(new aj4(frameLayout, (byte) 1));
                linearLayout.addView(ub9Var, vxe.l(1.0f, -1, 0));
                frameLayout.addView(linearLayout, vxe.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout.d();
                frameLayout.setFitsSystemWindows(true);
                frameLayout.setWillNotDraw(false);
                a = frameLayout;
                launchActivity.v0.addView((View) frameLayout, new FrameLayout.LayoutParams(-1, -1));
                jn4 jn4Var2 = a;
                jn4Var2.a.setVisibility(0);
                uua uuaVar = new uua(new vm4(0.0f));
                uuaVar.m = pp1.j(1000.0f, 750.0f, 0.75f);
                uuaVar.b(new s10(jn4Var2, (byte) 4));
                uuaVar.h();
            } else {
                jn4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                wja.t1 = z;
                wja.x();
            }
        }
    }
}

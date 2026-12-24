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
public abstract class i0f {
    public static hp4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        boolean z3;
        hp4 hp4Var = a;
        if (hp4Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                ?? frameLayout = new FrameLayout(launchActivity);
                frameLayout.r = new cp4(frameLayout, (byte) 2);
                frameLayout.F = new ArrayList();
                fp4 fp4Var = new fp4(frameLayout);
                frameLayout.e = launchActivity.getSharedPreferences("floating_debug", 0);
                frameLayout.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                pr4 pr4Var = new pr4(launchActivity, fp4Var);
                ((GestureDetector) pr4Var.b).setIsLongpressEnabled(false);
                k9a k9aVar = new k9a(frameLayout, launchActivity, pr4Var, (byte) 15);
                frameLayout.a = k9aVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(2131231041);
                r1c.s(imageView, p0c.I9, null, PorterDuff.Mode.SRC_IN);
                k9aVar.addView(imageView);
                k9aVar.setVisibility(8);
                frameLayout.addView(k9aVar, n6f.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                frameLayout.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                frameLayout.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(wi6.M0(2131751602, null));
                textView.setTypeface(bm.o());
                textView.setPadding(bm.M(24.0f), bm.M(19.0f), bm.M(24.0f), bm.M(19.0f));
                linearLayout.addView(textView, n6f.o(-1, -2));
                bi9 bi9Var = new bi9(launchActivity, null);
                frameLayout.E = bi9Var;
                bi9Var.setLayoutManager(new cc6());
                bi9Var.setAdapter(new o82((hp4) frameLayout, launchActivity));
                bi9Var.setOnItemClickListener(new wk4(frameLayout, (byte) 1));
                linearLayout.addView(bi9Var, n6f.l(1.0f, -1, 0));
                frameLayout.addView(linearLayout, n6f.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout.d();
                frameLayout.setFitsSystemWindows(true);
                frameLayout.setWillNotDraw(false);
                a = frameLayout;
                launchActivity.v0.addView((View) frameLayout, new FrameLayout.LayoutParams(-1, -1));
                hp4 hp4Var2 = a;
                hp4Var2.a.setVisibility(0);
                l1b l1bVar = new l1b(new to4(0.0f));
                l1bVar.m = xr1.n(1000.0f, 750.0f, 0.75f);
                l1bVar.b(new p20(hp4Var2, (byte) 4));
                l1bVar.h();
            } else {
                hp4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                hqa.u1 = z;
                hqa.z();
            }
        }
    }
}

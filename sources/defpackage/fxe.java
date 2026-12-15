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
public abstract class fxe {
    public static gp4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        boolean z3;
        gp4 gp4Var = a;
        if (gp4Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                ?? frameLayout = new FrameLayout(launchActivity);
                frameLayout.r = new bp4(frameLayout, (byte) 2);
                frameLayout.F = new ArrayList();
                ep4 ep4Var = new ep4(frameLayout);
                frameLayout.e = launchActivity.getSharedPreferences("floating_debug", 0);
                frameLayout.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                ul4 ul4Var = new ul4(launchActivity, ep4Var);
                ((GestureDetector) ul4Var.b).setIsLongpressEnabled(false);
                j7a j7aVar = new j7a(frameLayout, launchActivity, ul4Var, (byte) 15);
                frameLayout.a = j7aVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(2131231041);
                xyb.s(imageView, vxb.I9, null, PorterDuff.Mode.SRC_IN);
                j7aVar.addView(imageView);
                j7aVar.setVisibility(8);
                frameLayout.addView(j7aVar, x2f.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                frameLayout.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                frameLayout.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(fi6.M0(2131751605, null));
                textView.setTypeface(bm.o());
                textView.setPadding(bm.M(24.0f), bm.M(19.0f), bm.M(24.0f), bm.M(19.0f));
                linearLayout.addView(textView, x2f.o(-1, -2));
                ag9 ag9Var = new ag9(launchActivity, null);
                frameLayout.E = ag9Var;
                ag9Var.setLayoutManager(new lb6());
                ag9Var.setAdapter(new t82((gp4) frameLayout, launchActivity));
                ag9Var.setOnItemClickListener(new xk4(frameLayout, (byte) 1));
                linearLayout.addView(ag9Var, x2f.l(1.0f, -1, 0));
                frameLayout.addView(linearLayout, x2f.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout.d();
                frameLayout.setFitsSystemWindows(true);
                frameLayout.setWillNotDraw(false);
                a = frameLayout;
                launchActivity.v0.addView((View) frameLayout, new FrameLayout.LayoutParams(-1, -1));
                gp4 gp4Var2 = a;
                gp4Var2.a.setVisibility(0);
                jza jzaVar = new jza(new so4(0.0f));
                jzaVar.m = ds1.n(1000.0f, 750.0f, 0.75f);
                jzaVar.b(new p20(gp4Var2, (byte) 4));
                jzaVar.h();
            } else {
                gp4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                doa.t1 = z;
                doa.x();
            }
        }
    }
}

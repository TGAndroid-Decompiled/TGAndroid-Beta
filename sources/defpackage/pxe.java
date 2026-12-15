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
public abstract class pxe {
    public static ip4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        boolean z3;
        ip4 ip4Var = a;
        if (ip4Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                ?? frameLayout = new FrameLayout(launchActivity);
                frameLayout.r = new dp4(frameLayout, (byte) 2);
                frameLayout.F = new ArrayList();
                gp4 gp4Var = new gp4(frameLayout);
                frameLayout.e = launchActivity.getSharedPreferences("floating_debug", 0);
                frameLayout.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                wl4 wl4Var = new wl4(launchActivity, gp4Var);
                ((GestureDetector) wl4Var.b).setIsLongpressEnabled(false);
                m7a m7aVar = new m7a(frameLayout, launchActivity, wl4Var, (byte) 15);
                frameLayout.a = m7aVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(2131231041);
                ezb.s(imageView, cyb.I9, null, PorterDuff.Mode.SRC_IN);
                m7aVar.addView(imageView);
                m7aVar.setVisibility(8);
                frameLayout.addView(m7aVar, h3f.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                frameLayout.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                frameLayout.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(hi6.M0(2131751605, null));
                textView.setTypeface(bm.o());
                textView.setPadding(bm.M(24.0f), bm.M(19.0f), bm.M(24.0f), bm.M(19.0f));
                linearLayout.addView(textView, h3f.o(-1, -2));
                dg9 dg9Var = new dg9(launchActivity, null);
                frameLayout.E = dg9Var;
                dg9Var.setLayoutManager(new nb6());
                dg9Var.setAdapter(new t82((ip4) frameLayout, launchActivity));
                dg9Var.setOnItemClickListener(new zk4(frameLayout, (byte) 1));
                linearLayout.addView(dg9Var, h3f.l(1.0f, -1, 0));
                frameLayout.addView(linearLayout, h3f.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout.d();
                frameLayout.setFitsSystemWindows(true);
                frameLayout.setWillNotDraw(false);
                a = frameLayout;
                launchActivity.v0.addView((View) frameLayout, new FrameLayout.LayoutParams(-1, -1));
                ip4 ip4Var2 = a;
                ip4Var2.a.setVisibility(0);
                mza mzaVar = new mza(new uo4(0.0f));
                mzaVar.m = ds1.n(1000.0f, 750.0f, 0.75f);
                mzaVar.b(new p20(ip4Var2, (byte) 4));
                mzaVar.h();
            } else {
                ip4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                goa.t1 = z;
                goa.x();
            }
        }
    }
}

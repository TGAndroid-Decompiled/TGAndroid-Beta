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
public abstract class ixh {
    public static rn4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        boolean z3;
        rn4 rn4Var = a;
        if (rn4Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                ?? frameLayout = new FrameLayout(launchActivity);
                frameLayout.r = new mn4(frameLayout, (byte) 2);
                frameLayout.I = new ArrayList();
                pn4 pn4Var = new pn4(frameLayout);
                frameLayout.e = launchActivity.getSharedPreferences("floating_debug", 0);
                frameLayout.J = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                lh3 lh3Var = new lh3(launchActivity, pn4Var);
                ((GestureDetector) lh3Var.b).setIsLongpressEnabled(false);
                o2a o2aVar = new o2a(frameLayout, launchActivity, lh3Var, (byte) 16);
                frameLayout.a = o2aVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(2131231042);
                bwe.s(imageView, ave.I9, null, PorterDuff.Mode.SRC_IN);
                o2aVar.addView(imageView);
                o2aVar.setVisibility(8);
                frameLayout.addView(o2aVar, g2i.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                frameLayout.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                frameLayout.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(rf6.M0(2131751569, null));
                textView.setTypeface(pm.o());
                textView.setPadding(pm.M(24.0f), pm.M(19.0f), pm.M(24.0f), pm.M(19.0f));
                linearLayout.addView(textView, g2i.o(-1, -2));
                rb9 rb9Var = new rb9(launchActivity, null);
                frameLayout.H = rb9Var;
                rb9Var.setLayoutManager(new l86());
                rb9Var.setAdapter(new st((Object) frameLayout, launchActivity, (byte) 9));
                rb9Var.setOnItemClickListener(new si4(frameLayout, (byte) 2));
                linearLayout.addView(rb9Var, g2i.l(1.0f, -1, 0));
                frameLayout.addView(linearLayout, g2i.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout.d();
                frameLayout.setFitsSystemWindows(true);
                frameLayout.setWillNotDraw(false);
                a = frameLayout;
                launchActivity.y0.addView((View) frameLayout, new FrameLayout.LayoutParams(-1, -1));
                rn4 rn4Var2 = a;
                rn4Var2.a.setVisibility(0);
                ata ataVar = new ata(new dn4(0.0f));
                ataVar.m = vp1.k(1000.0f, 750.0f, 0.75f);
                ataVar.b(new e30(rn4Var2, (byte) 4));
                ataVar.h();
            } else {
                rn4Var.getClass();
                launchActivity.y0.removeView(a);
                a = null;
            }
            if (z2) {
                oia.t1 = z;
                oia.z();
            }
        }
    }
}

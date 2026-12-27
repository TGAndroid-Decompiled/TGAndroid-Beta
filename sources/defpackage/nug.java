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
public abstract class nug {
    public static au4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        boolean z3;
        au4 au4Var = a;
        if (au4Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                ?? frameLayout = new FrameLayout(launchActivity);
                frameLayout.r = new vt4(frameLayout, (byte) 2);
                frameLayout.I = new ArrayList();
                yt4 yt4Var = new yt4(frameLayout);
                frameLayout.e = launchActivity.getSharedPreferences("floating_debug", 0);
                frameLayout.J = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                hk3 hk3Var = new hk3(launchActivity, yt4Var);
                ((GestureDetector) hk3Var.b).setIsLongpressEnabled(false);
                pga pgaVar = new pga(frameLayout, launchActivity, hk3Var, (byte) 15);
                frameLayout.a = pgaVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(2131231042);
                qsd.s(imageView, ord.I9, null, PorterDuff.Mode.SRC_IN);
                pgaVar.addView(imageView);
                pgaVar.setVisibility(8);
                frameLayout.addView(pgaVar, tzg.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                frameLayout.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                frameLayout.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(qo6.M0(2131751569, null));
                textView.setTypeface(an.o());
                textView.setPadding(an.M(24.0f), an.M(19.0f), an.M(24.0f), an.M(19.0f));
                linearLayout.addView(textView, tzg.o(-1, -2));
                oo9 oo9Var = new oo9(launchActivity, null);
                frameLayout.H = oo9Var;
                oo9Var.setLayoutManager(new xh6());
                oo9Var.setAdapter(new ma2((au4) frameLayout, launchActivity));
                oo9Var.setOnItemClickListener(new uo4(frameLayout, (byte) 2));
                linearLayout.addView(oo9Var, tzg.l(1.0f, -1, 0));
                frameLayout.addView(linearLayout, tzg.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout.d();
                frameLayout.setFitsSystemWindows(true);
                frameLayout.setWillNotDraw(false);
                a = frameLayout;
                launchActivity.y0.addView((View) frameLayout, new FrameLayout.LayoutParams(-1, -1));
                au4 au4Var2 = a;
                au4Var2.a.setVisibility(0);
                z8b z8bVar = new z8b(new mt4(0.0f));
                z8bVar.m = xr1.k(1000.0f, 750.0f, 0.75f);
                z8bVar.b(new y30(au4Var2, (byte) 4));
                z8bVar.h();
            } else {
                au4Var.getClass();
                launchActivity.y0.removeView(a);
                a = null;
            }
            if (z2) {
                pxa.t1 = z;
                pxa.z();
            }
        }
    }
}

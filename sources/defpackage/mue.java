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
public abstract class mue {
    public static oo4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        boolean z3;
        oo4 oo4Var = a;
        if (oo4Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                ?? frameLayout = new FrameLayout(launchActivity);
                frameLayout.r = new jo4(frameLayout, (byte) 2);
                frameLayout.F = new ArrayList();
                mo4 mo4Var = new mo4(frameLayout);
                frameLayout.e = launchActivity.getSharedPreferences("floating_debug", 0);
                frameLayout.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                ad3 ad3Var = new ad3(launchActivity, mo4Var);
                ((GestureDetector) ad3Var.b).setIsLongpressEnabled(false);
                ku kuVar = new ku(frameLayout, launchActivity, ad3Var, (byte) 14);
                frameLayout.a = kuVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(2131231041);
                qwb.s(imageView, svb.O9, null, PorterDuff.Mode.SRC_IN);
                kuVar.addView(imageView);
                kuVar.setVisibility(8);
                frameLayout.addView(kuVar, n0f.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                frameLayout.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                frameLayout.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(fg6.M0(2131751604, null));
                textView.setTypeface(ul.o());
                textView.setPadding(ul.M(24.0f), ul.M(19.0f), ul.M(24.0f), ul.M(19.0f));
                linearLayout.addView(textView, n0f.o(-1, -2));
                ce9 ce9Var = new ce9(launchActivity, null);
                frameLayout.E = ce9Var;
                ce9Var.setLayoutManager(new l96());
                ce9Var.setAdapter(new v30((oo4) frameLayout, launchActivity));
                ce9Var.setOnItemClickListener(new hk4(frameLayout, (byte) 1));
                linearLayout.addView(ce9Var, n0f.l(1.0f, -1, 0));
                frameLayout.addView(linearLayout, n0f.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout.d();
                frameLayout.setFitsSystemWindows(true);
                frameLayout.setWillNotDraw(false);
                a = frameLayout;
                launchActivity.v0.addView((View) frameLayout, new FrameLayout.LayoutParams(-1, -1));
                oo4 oo4Var2 = a;
                oo4Var2.a.setVisibility(0);
                jxa jxaVar = new jxa(new ao4(0.0f));
                jxaVar.m = iq1.l(1000.0f, 750.0f, 0.75f);
                jxaVar.b(new l20(oo4Var2, (byte) 4));
                jxaVar.h();
            } else {
                oo4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                fma.s1 = z;
                fma.x();
            }
        }
    }
}

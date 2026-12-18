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
public abstract class q8f {
    public static bt4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        boolean z3;
        bt4 bt4Var = a;
        if (bt4Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                ?? frameLayout = new FrameLayout(launchActivity);
                frameLayout.r = new ws4(frameLayout, (byte) 2);
                frameLayout.I = new ArrayList();
                zs4 zs4Var = new zs4(frameLayout);
                frameLayout.e = launchActivity.getSharedPreferences("floating_debug", 0);
                frameLayout.J = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                hn4 hn4Var = new hn4(launchActivity, zs4Var);
                ((GestureDetector) hn4Var.b).setIsLongpressEnabled(false);
                gfa gfaVar = new gfa(frameLayout, launchActivity, hn4Var, (byte) 15);
                frameLayout.a = gfaVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(2131231041);
                m7c.s(imageView, j6c.I9, null, PorterDuff.Mode.SRC_IN);
                gfaVar.addView(imageView);
                gfaVar.setVisibility(8);
                frameLayout.addView(gfaVar, zdf.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                frameLayout.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                frameLayout.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(on6.M0(2131751605, null));
                textView.setTypeface(cm.o());
                textView.setPadding(cm.M(24.0f), cm.M(19.0f), cm.M(24.0f), cm.M(19.0f));
                linearLayout.addView(textView, zdf.o(-1, -2));
                bn9 bn9Var = new bn9(launchActivity, null);
                frameLayout.H = bn9Var;
                bn9Var.setLayoutManager(new ug6());
                bn9Var.setAdapter(new w92((bt4) frameLayout, launchActivity));
                bn9Var.setOnItemClickListener(new qo4(frameLayout, (byte) 1));
                linearLayout.addView(bn9Var, zdf.l(1.0f, -1, 0));
                frameLayout.addView(linearLayout, zdf.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout.d();
                frameLayout.setFitsSystemWindows(true);
                frameLayout.setWillNotDraw(false);
                a = frameLayout;
                launchActivity.y0.addView((View) frameLayout, new FrameLayout.LayoutParams(-1, -1));
                bt4 bt4Var2 = a;
                bt4Var2.a.setVisibility(0);
                j7b j7bVar = new j7b(new ns4(0.0f));
                j7bVar.m = fr1.k(1000.0f, 750.0f, 0.75f);
                j7bVar.b(new z20(bt4Var2, (byte) 4));
                j7bVar.h();
            } else {
                bt4Var.getClass();
                launchActivity.y0.removeView(a);
                a = null;
            }
            if (z2) {
                hwa.t1 = z;
                hwa.x();
            }
        }
    }
}

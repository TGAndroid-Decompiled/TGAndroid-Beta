package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class fn4 implements Runnable {
    public final byte a;
    public final kn4 b;

    public fn4(kn4 kn4Var, byte b) {
        this.a = b;
        this.b = kn4Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        byte b = this.a;
        kn4 kn4Var = this.b;
        switch (b) {
            case 0:
                e Q = LaunchActivity.Q();
                ?? yx0Var = new yx0(Q.getParentActivity(), false);
                if (Q.getFragmentView() instanceof vra) {
                    yx0Var.h1 = (vra) Q.getFragmentView();
                }
                Activity parentActivity = Q.getParentActivity();
                LinearLayout l = of4.l(parentActivity, 1);
                TextView textView = new TextView(parentActivity);
                textView.setText("Saturation " + (jl0.i1 * 5.0f));
                int i7 = ctb.n5;
                aub.X(textView, i7, null);
                yo8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                int i8 = 5;
                if (ve6.a0) {
                    i = 3;
                } else {
                    i = 5;
                }
                textView.setGravity(i | 48);
                if (ve6.a0) {
                    i2 = 3;
                } else {
                    i2 = 5;
                }
                l.addView(textView, uxe.d(-2, -1.0f, i2 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                o3a o3aVar = new o3a(parentActivity);
                o3aVar.setDelegate(new u07(yx0Var, textView, (byte) 8));
                o3aVar.setReportChanges(true);
                l.addView(o3aVar, uxe.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setText("Alpha " + jl0.k1);
                aub.X(textView2, i7, null);
                yo8.w(textView2, 1, 16.0f, 1, 1);
                textView2.setSingleLine(true);
                if (ve6.a0) {
                    i3 = 3;
                } else {
                    i3 = 5;
                }
                textView2.setGravity(i3 | 48);
                if (ve6.a0) {
                    i4 = 3;
                } else {
                    i4 = 5;
                }
                l.addView(textView2, uxe.d(-2, -1.0f, i4 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                o3a o3aVar2 = new o3a(parentActivity);
                o3aVar2.setDelegate(new ni2(yx0Var, textView2, false, (byte) 10));
                o3aVar2.setReportChanges(true);
                l.addView(o3aVar2, uxe.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText("Blur Radius");
                aub.X(textView3, i7, null);
                yo8.w(textView3, 1, 16.0f, 1, 1);
                textView3.setSingleLine(true);
                if (ve6.a0) {
                    i5 = 3;
                } else {
                    i5 = 5;
                }
                textView3.setGravity(i5 | 48);
                if (ve6.a0) {
                    i8 = 3;
                }
                l.addView(textView3, uxe.d(-2, -1.0f, i8 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                o3a o3aVar3 = new o3a(parentActivity);
                o3aVar3.setDelegate(new yl6(yx0Var, (byte) 10));
                o3aVar3.setReportChanges(true);
                l.addView(o3aVar3, uxe.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                l.addOnLayoutChangeListener(new il0(o3aVar, o3aVar3, o3aVar2));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(l);
                yx0Var.N = scrollView;
                yx0Var.show();
                kn4Var.c(false);
                return;
            case 1:
                vja.J();
                Context context = kn4Var.getContext();
                if (vja.F0) {
                    i6 = 2131751575;
                } else {
                    i6 = 2131751576;
                }
                Toast.makeText(context, ve6.M0(i6, null), 0).show();
                return;
            case 2:
                ProfileActivity.l3((Activity) kn4Var.getContext(), false);
                return;
            default:
                kn4Var.n = true;
                try {
                    kn4Var.performHapticFeedback(0);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}

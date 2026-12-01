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
public final class en4 implements Runnable {
    public final byte a;
    public final jn4 b;

    public en4(jn4 jn4Var, byte b) {
        this.a = b;
        this.b = jn4Var;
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
        jn4 jn4Var = this.b;
        switch (b) {
            case 0:
                e Q = LaunchActivity.Q();
                ?? yx0Var = new yx0(Q.getParentActivity(), false);
                if (Q.getFragmentView() instanceof wra) {
                    yx0Var.h1 = (wra) Q.getFragmentView();
                }
                Activity parentActivity = Q.getParentActivity();
                LinearLayout l = nf4.l(parentActivity, 1);
                TextView textView = new TextView(parentActivity);
                textView.setText("Saturation " + (jl0.i1 * 5.0f));
                int i7 = etb.n5;
                cub.X(textView, i7, null);
                zo8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                int i8 = 5;
                if (ue6.a0) {
                    i = 3;
                } else {
                    i = 5;
                }
                textView.setGravity(i | 48);
                if (ue6.a0) {
                    i2 = 3;
                } else {
                    i2 = 5;
                }
                l.addView(textView, vxe.d(-2, -1.0f, i2 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                p3a p3aVar = new p3a(parentActivity);
                p3aVar.setDelegate(new t07(yx0Var, textView, (byte) 8));
                p3aVar.setReportChanges(true);
                l.addView(p3aVar, vxe.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setText("Alpha " + jl0.k1);
                cub.X(textView2, i7, null);
                zo8.w(textView2, 1, 16.0f, 1, 1);
                textView2.setSingleLine(true);
                if (ue6.a0) {
                    i3 = 3;
                } else {
                    i3 = 5;
                }
                textView2.setGravity(i3 | 48);
                if (ue6.a0) {
                    i4 = 3;
                } else {
                    i4 = 5;
                }
                l.addView(textView2, vxe.d(-2, -1.0f, i4 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                p3a p3aVar2 = new p3a(parentActivity);
                p3aVar2.setDelegate(new ni2(yx0Var, textView2, false, (byte) 10));
                p3aVar2.setReportChanges(true);
                l.addView(p3aVar2, vxe.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText("Blur Radius");
                cub.X(textView3, i7, null);
                zo8.w(textView3, 1, 16.0f, 1, 1);
                textView3.setSingleLine(true);
                if (ue6.a0) {
                    i5 = 3;
                } else {
                    i5 = 5;
                }
                textView3.setGravity(i5 | 48);
                if (ue6.a0) {
                    i8 = 3;
                }
                l.addView(textView3, vxe.d(-2, -1.0f, i8 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                p3a p3aVar3 = new p3a(parentActivity);
                p3aVar3.setDelegate(new xl6(yx0Var, (byte) 10));
                p3aVar3.setReportChanges(true);
                l.addView(p3aVar3, vxe.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                l.addOnLayoutChangeListener(new il0(p3aVar, p3aVar3, p3aVar2));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(l);
                yx0Var.N = scrollView;
                yx0Var.show();
                jn4Var.c(false);
                return;
            case 1:
                wja.J();
                Context context = jn4Var.getContext();
                if (wja.F0) {
                    i6 = 2131751575;
                } else {
                    i6 = 2131751576;
                }
                Toast.makeText(context, ue6.M0(i6, null), 0).show();
                return;
            case 2:
                ProfileActivity.m3((Activity) jn4Var.getContext(), false);
                return;
            default:
                jn4Var.n = true;
                try {
                    jn4Var.performHapticFeedback(0);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}

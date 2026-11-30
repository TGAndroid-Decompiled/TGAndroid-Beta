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
public final class hm4 implements Runnable {
    public final byte a;
    public final mm4 b;

    public hm4(mm4 mm4Var, byte b) {
        this.a = b;
        this.b = mm4Var;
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
        mm4 mm4Var = this.b;
        switch (b) {
            case 0:
                e Q = LaunchActivity.Q();
                ?? nx0Var = new nx0(Q.getParentActivity(), false);
                if (Q.getFragmentView() instanceof rqa) {
                    nx0Var.l1 = (rqa) Q.getFragmentView();
                }
                Activity parentActivity = Q.getParentActivity();
                LinearLayout l = se4.l(parentActivity, 1);
                TextView textView = new TextView(parentActivity);
                textView.setText("Saturation " + (yk0.m1 * 5.0f));
                int i7 = xrb.n5;
                vsb.X(textView, i7, null);
                tn8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                int i8 = 5;
                if (xd6.a0) {
                    i = 3;
                } else {
                    i = 5;
                }
                textView.setGravity(i | 48);
                if (xd6.a0) {
                    i2 = 3;
                } else {
                    i2 = 5;
                }
                l.addView(textView, rwe.d(-2, -1.0f, i2 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                m2a m2aVar = new m2a(parentActivity);
                m2aVar.setDelegate(new vz6((Object) nx0Var, textView, (byte) 8));
                m2aVar.setReportChanges(true);
                l.addView(m2aVar, rwe.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setText("Alpha " + yk0.o1);
                vsb.X(textView2, i7, null);
                tn8.w(textView2, 1, 16.0f, 1, 1);
                textView2.setSingleLine(true);
                if (xd6.a0) {
                    i3 = 3;
                } else {
                    i3 = 5;
                }
                textView2.setGravity(i3 | 48);
                if (xd6.a0) {
                    i4 = 3;
                } else {
                    i4 = 5;
                }
                l.addView(textView2, rwe.d(-2, -1.0f, i4 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                m2a m2aVar2 = new m2a(parentActivity);
                m2aVar2.setDelegate(new uh2(nx0Var, textView2, false, (byte) 10));
                m2aVar2.setReportChanges(true);
                l.addView(m2aVar2, rwe.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText("Blur Radius");
                vsb.X(textView3, i7, null);
                tn8.w(textView3, 1, 16.0f, 1, 1);
                textView3.setSingleLine(true);
                if (xd6.a0) {
                    i5 = 3;
                } else {
                    i5 = 5;
                }
                textView3.setGravity(i5 | 48);
                if (xd6.a0) {
                    i8 = 3;
                }
                l.addView(textView3, rwe.d(-2, -1.0f, i8 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                m2a m2aVar3 = new m2a(parentActivity);
                m2aVar3.setDelegate(new al6(nx0Var, (byte) 9));
                m2aVar3.setReportChanges(true);
                l.addView(m2aVar3, rwe.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                l.addOnLayoutChangeListener(new xk0(m2aVar, m2aVar3, m2aVar2));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(l);
                nx0Var.O = scrollView;
                nx0Var.show();
                mm4Var.c(false);
                return;
            case 1:
                qia.J();
                Context context = mm4Var.getContext();
                if (qia.F0) {
                    i6 = 2131751575;
                } else {
                    i6 = 2131751576;
                }
                Toast.makeText(context, xd6.M0(i6, null), 0).show();
                return;
            case 2:
                ProfileActivity.l3((Activity) mm4Var.getContext(), false);
                return;
            default:
                mm4Var.n = true;
                try {
                    mm4Var.performHapticFeedback(0);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}

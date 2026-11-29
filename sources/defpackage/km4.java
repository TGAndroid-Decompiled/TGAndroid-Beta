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
public final class km4 implements Runnable {
    public final byte a;
    public final pm4 b;

    public km4(pm4 pm4Var, byte b) {
        this.a = b;
        this.b = pm4Var;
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
        pm4 pm4Var = this.b;
        switch (b) {
            case 0:
                e Q = LaunchActivity.Q();
                ?? my0Var = new my0(Q.getParentActivity(), false);
                if (Q.getFragmentView() instanceof rpa) {
                    my0Var.l1 = (rpa) Q.getFragmentView();
                }
                Activity parentActivity = Q.getParentActivity();
                LinearLayout m = ht2.m(parentActivity, 1);
                TextView textView = new TextView(parentActivity);
                textView.setText("Saturation " + (yl0.m1 * 5.0f));
                int i7 = brb.n5;
                asb.X(textView, i7, null);
                um8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                int i8 = 5;
                if (nd6.a0) {
                    i = 3;
                } else {
                    i = 5;
                }
                textView.setGravity(i | 48);
                if (nd6.a0) {
                    i2 = 3;
                } else {
                    i2 = 5;
                }
                m.addView(textView, dve.d(-2, -1.0f, i2 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                n1a n1aVar = new n1a(parentActivity);
                n1aVar.setDelegate(new si2(my0Var, textView, false, (byte) 10));
                n1aVar.setReportChanges(true);
                m.addView(n1aVar, dve.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setText("Alpha " + yl0.o1);
                asb.X(textView2, i7, null);
                um8.w(textView2, 1, 16.0f, 1, 1);
                textView2.setSingleLine(true);
                if (nd6.a0) {
                    i3 = 3;
                } else {
                    i3 = 5;
                }
                textView2.setGravity(i3 | 48);
                if (nd6.a0) {
                    i4 = 3;
                } else {
                    i4 = 5;
                }
                m.addView(textView2, dve.d(-2, -1.0f, i4 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                n1a n1aVar2 = new n1a(parentActivity);
                n1aVar2.setDelegate(new nz6(my0Var, textView2, false, (byte) 9));
                n1aVar2.setReportChanges(true);
                m.addView(n1aVar2, dve.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText("Blur Radius");
                asb.X(textView3, i7, null);
                um8.w(textView3, 1, 16.0f, 1, 1);
                textView3.setSingleLine(true);
                if (nd6.a0) {
                    i5 = 3;
                } else {
                    i5 = 5;
                }
                textView3.setGravity(i5 | 48);
                if (nd6.a0) {
                    i8 = 3;
                }
                m.addView(textView3, dve.d(-2, -1.0f, i8 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                n1a n1aVar3 = new n1a(parentActivity);
                n1aVar3.setDelegate(new rk6(my0Var, (byte) 9));
                n1aVar3.setReportChanges(true);
                m.addView(n1aVar3, dve.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                m.addOnLayoutChangeListener(new xl0(n1aVar, n1aVar3, n1aVar2));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(m);
                my0Var.O = scrollView;
                my0Var.show();
                pm4Var.c(false);
                return;
            case 1:
                rha.J();
                Context context = pm4Var.getContext();
                if (rha.F0) {
                    i6 = 2131751551;
                } else {
                    i6 = 2131751552;
                }
                Toast.makeText(context, nd6.M0(i6, null), 0).show();
                return;
            case 2:
                ProfileActivity.p3((Activity) pm4Var.getContext(), false);
                return;
            default:
                pm4Var.n = true;
                try {
                    pm4Var.performHapticFeedback(0);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}

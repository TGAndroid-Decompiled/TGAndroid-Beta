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
public final class io4 implements Runnable {
    public final byte a;
    public final no4 b;

    public io4(no4 no4Var, byte b) {
        this.a = b;
        this.b = no4Var;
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
        no4 no4Var = this.b;
        switch (b) {
            case 0:
                e Q = LaunchActivity.Q();
                ?? ly0Var = new ly0(Q.getParentActivity(), false);
                if (Q.getFragmentView() instanceof bua) {
                    ly0Var.h1 = (bua) Q.getFragmentView();
                }
                Activity parentActivity = Q.getParentActivity();
                LinearLayout l = tg4.l(parentActivity, 1);
                TextView textView = new TextView(parentActivity);
                textView.setText("Saturation " + (wl0.i1 * 5.0f));
                int i7 = lvb.n5;
                jwb.X(textView, i7, null);
                xq8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                int i8 = 5;
                if (ag6.a0) {
                    i = 3;
                } else {
                    i = 5;
                }
                textView.setGravity(i | 48);
                if (ag6.a0) {
                    i2 = 3;
                } else {
                    i2 = 5;
                }
                l.addView(textView, j0f.d(-2, -1.0f, i2 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                n5a n5aVar = new n5a(parentActivity);
                n5aVar.setDelegate(new y17(ly0Var, textView, (byte) 8));
                n5aVar.setReportChanges(true);
                l.addView(n5aVar, j0f.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setText("Alpha " + wl0.k1);
                jwb.X(textView2, i7, null);
                xq8.w(textView2, 1, 16.0f, 1, 1);
                textView2.setSingleLine(true);
                if (ag6.a0) {
                    i3 = 3;
                } else {
                    i3 = 5;
                }
                textView2.setGravity(i3 | 48);
                if (ag6.a0) {
                    i4 = 3;
                } else {
                    i4 = 5;
                }
                l.addView(textView2, j0f.d(-2, -1.0f, i4 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                n5a n5aVar2 = new n5a(parentActivity);
                n5aVar2.setDelegate(new aj2(ly0Var, textView2, false, (byte) 10));
                n5aVar2.setReportChanges(true);
                l.addView(n5aVar2, j0f.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText("Blur Radius");
                jwb.X(textView3, i7, null);
                xq8.w(textView3, 1, 16.0f, 1, 1);
                textView3.setSingleLine(true);
                if (ag6.a0) {
                    i5 = 3;
                } else {
                    i5 = 5;
                }
                textView3.setGravity(i5 | 48);
                if (ag6.a0) {
                    i8 = 3;
                }
                l.addView(textView3, j0f.d(-2, -1.0f, i8 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                n5a n5aVar3 = new n5a(parentActivity);
                n5aVar3.setDelegate(new ng9(ly0Var, (byte) 11));
                n5aVar3.setReportChanges(true);
                l.addView(n5aVar3, j0f.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                l.addOnLayoutChangeListener(new vl0(n5aVar, n5aVar3, n5aVar2));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(l);
                ly0Var.N = scrollView;
                ly0Var.show();
                no4Var.c(false);
                return;
            case 1:
                tla.J();
                Context context = no4Var.getContext();
                if (tla.E0) {
                    i6 = 2131751575;
                } else {
                    i6 = 2131751576;
                }
                Toast.makeText(context, ag6.M0(i6, null), 0).show();
                return;
            case 2:
                ProfileActivity.m3((Activity) no4Var.getContext(), false);
                return;
            default:
                no4Var.n = true;
                try {
                    no4Var.performHapticFeedback(0);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}

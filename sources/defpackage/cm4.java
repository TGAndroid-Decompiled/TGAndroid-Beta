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
public final class cm4 implements Runnable {
    public final byte a;
    public final hm4 b;

    public cm4(hm4 hm4Var, byte b) {
        this.a = b;
        this.b = hm4Var;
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
        hm4 hm4Var = this.b;
        switch (b) {
            case 0:
                e Q = LaunchActivity.Q();
                ?? nx0Var = new nx0(Q.getParentActivity(), false);
                if (Q.getFragmentView() instanceof jpa) {
                    nx0Var.l1 = (jpa) Q.getFragmentView();
                }
                Activity parentActivity = Q.getParentActivity();
                LinearLayout m = ks2.m(parentActivity, 1);
                TextView textView = new TextView(parentActivity);
                textView.setText("Saturation " + (yk0.m1 * 5.0f));
                int i7 = pqb.n5;
                nrb.X(textView, i7, null);
                km8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                int i8 = 5;
                if (sc6.a0) {
                    i = 3;
                } else {
                    i = 5;
                }
                textView.setGravity(i | 48);
                if (sc6.a0) {
                    i2 = 3;
                } else {
                    i2 = 5;
                }
                m.addView(textView, que.d(-2, -1.0f, i2 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                f1a f1aVar = new f1a(parentActivity);
                f1aVar.setDelegate(new uy6((Object) nx0Var, textView, (byte) 8));
                f1aVar.setReportChanges(true);
                m.addView(f1aVar, que.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setText("Alpha " + yk0.o1);
                nrb.X(textView2, i7, null);
                km8.w(textView2, 1, 16.0f, 1, 1);
                textView2.setSingleLine(true);
                if (sc6.a0) {
                    i3 = 3;
                } else {
                    i3 = 5;
                }
                textView2.setGravity(i3 | 48);
                if (sc6.a0) {
                    i4 = 3;
                } else {
                    i4 = 5;
                }
                m.addView(textView2, que.d(-2, -1.0f, i4 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                f1a f1aVar2 = new f1a(parentActivity);
                f1aVar2.setDelegate(new th2(nx0Var, textView2, false, (byte) 10));
                f1aVar2.setReportChanges(true);
                m.addView(f1aVar2, que.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText("Blur Radius");
                nrb.X(textView3, i7, null);
                km8.w(textView3, 1, 16.0f, 1, 1);
                textView3.setSingleLine(true);
                if (sc6.a0) {
                    i5 = 3;
                } else {
                    i5 = 5;
                }
                textView3.setGravity(i5 | 48);
                if (sc6.a0) {
                    i8 = 3;
                }
                m.addView(textView3, que.d(-2, -1.0f, i8 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                f1a f1aVar3 = new f1a(parentActivity);
                f1aVar3.setDelegate(new wj6(nx0Var, (byte) 10));
                f1aVar3.setReportChanges(true);
                m.addView(f1aVar3, que.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                m.addOnLayoutChangeListener(new xk0(f1aVar, f1aVar3, f1aVar2));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(m);
                nx0Var.O = scrollView;
                nx0Var.show();
                hm4Var.c(false);
                return;
            case 1:
                kha.J();
                Context context = hm4Var.getContext();
                if (kha.F0) {
                    i6 = 2131751575;
                } else {
                    i6 = 2131751576;
                }
                Toast.makeText(context, sc6.M0(i6, null), 0).show();
                return;
            case 2:
                ProfileActivity.l3((Activity) hm4Var.getContext(), false);
                return;
            default:
                hm4Var.n = true;
                try {
                    hm4Var.performHapticFeedback(0);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}

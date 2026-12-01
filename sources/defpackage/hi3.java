package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;
public final class hi3 implements Runnable {
    public final byte a;
    public final yk3 b;

    public hi3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override
    public final void run() {
        t4c t4cVar;
        byte b = this.a;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                yk3Var.fragmentView.dispatchTouchEvent(gl.S());
                return;
            case 1:
                yk3Var.presentFragment(new ThemeActivity(1));
                return;
            case 2:
                yk3Var.getMessagesController().W4(yk3Var.w3(), false);
                return;
            case 3:
                if (LaunchActivity.Q() != null) {
                    yk3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            case 4:
                xk3[] xk3VarArr = yk3Var.f0;
                if (xk3VarArr != null) {
                    for (xk3 xk3Var : xk3VarArr) {
                        xk3Var.a.requestLayout();
                    }
                }
                yk3Var.n5();
                View view = yk3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 5:
                fk3 fk3Var = yk3Var.D0;
                if (fk3Var != null && fk3Var.B0) {
                    fk3Var.R(false);
                    return;
                }
                yk3Var.Y.r.getText().clear();
                gl.u1(yk3Var.Y.r);
                yk3Var.Y.r.clearFocus();
                yk3Var.Z.b(false);
                return;
            case 6:
                if (yk3Var.T0 != 10) {
                    yk3Var.A3(false);
                }
                if (yk3Var.M && yk3Var.u3().H()) {
                    yk3Var.F0.h();
                    return;
                } else {
                    yk3Var.Q4(true, true);
                    return;
                }
            case 7:
                bb2 bb2Var = yk3Var.A1;
                if (bb2Var != null) {
                    bb2Var.d();
                }
                yk3Var.N2();
                yk3Var.O2();
                ij3 ij3Var = yk3Var.E1;
                if (ij3Var != null) {
                    ij3Var.setTranslationY(-yk3Var.w.d());
                    return;
                }
                return;
            case 8:
                yk3Var.v4();
                return;
            case 9:
                yk3Var.T3();
                return;
            case 10:
                yk3Var.getNotificationCenter().k(24, new Object[0]);
                return;
            case 11:
                yk3Var.h3();
                return;
            case 12:
                yk3Var.p5();
                return;
            case 13:
                yk3Var.P3();
                return;
            case 14:
                yk3Var.K3();
                return;
            case 15:
                yk3Var.getMessagesController().v4(0L, "SETUP_LOGIN_EMAIL");
                return;
            case 16:
                kj5 kj5Var = yk3Var.r0;
                if (kj5Var != null) {
                    kj5Var.f(true);
                }
                yk3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            case 17:
                yk3Var.f0[0].a.requestLayout();
                qj3 qj3Var = yk3Var.H3;
                if (qj3Var != null && (qj3Var.getFragment() instanceof t4c)) {
                    t4cVar = (t4c) yk3Var.H3.getFragment();
                } else {
                    t4cVar = null;
                }
                if (t4cVar != null) {
                    t4cVar.B0();
                }
                yk3Var.b3(false);
                yk3Var.n5();
                fk3 fk3Var2 = yk3Var.D0;
                if (fk3Var2 != null) {
                    fk3Var2.invalidate();
                    return;
                }
                return;
            case 18:
                yk3Var.x5();
                return;
            default:
                h31.e();
                yk3Var.presentFragment(new SessionsActivity(0));
                return;
        }
    }
}

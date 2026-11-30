package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;
public final class lh3 implements Runnable {
    public final byte a;
    public final dk3 b;

    public lh3(dk3 dk3Var, byte b) {
        this.a = b;
        this.b = dk3Var;
    }

    @Override
    public final void run() {
        k2c k2cVar;
        byte b = this.a;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                dk3Var.fragmentView.dispatchTouchEvent(gl.S());
                return;
            case 1:
                dk3Var.presentFragment(new ThemeActivity(1));
                return;
            case 2:
                dk3Var.getMessagesController().W4(dk3Var.w3(), false);
                return;
            case 3:
                if (LaunchActivity.Q() != null) {
                    dk3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            case 4:
                ck3[] ck3VarArr = dk3Var.f0;
                if (ck3VarArr != null) {
                    for (ck3 ck3Var : ck3VarArr) {
                        ck3Var.a.requestLayout();
                    }
                }
                dk3Var.n5();
                View view = dk3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 5:
                kj3 kj3Var = dk3Var.D0;
                if (kj3Var != null && kj3Var.B0) {
                    kj3Var.S(false);
                    return;
                }
                dk3Var.Y.r.getText().clear();
                gl.u1(dk3Var.Y.r);
                dk3Var.Y.r.clearFocus();
                dk3Var.Z.b(false);
                return;
            case 6:
                if (dk3Var.T0 != 10) {
                    dk3Var.A3(false);
                }
                if (dk3Var.M && dk3Var.u3().H()) {
                    dk3Var.F0.h();
                    return;
                } else {
                    dk3Var.Q4(true, true);
                    return;
                }
            case 7:
                ga2 ga2Var = dk3Var.A1;
                if (ga2Var != null) {
                    ga2Var.d();
                }
                dk3Var.N2();
                dk3Var.O2();
                mi3 mi3Var = dk3Var.E1;
                if (mi3Var != null) {
                    mi3Var.setTranslationY(-dk3Var.w.d());
                    return;
                }
                return;
            case 8:
                dk3Var.v4();
                return;
            case 9:
                dk3Var.T3();
                return;
            case 10:
                dk3Var.getNotificationCenter().k(24, new Object[0]);
                return;
            case 11:
                dk3Var.h3();
                return;
            case 12:
                dk3Var.p5();
                return;
            case 13:
                dk3Var.P3();
                return;
            case 14:
                dk3Var.K3();
                return;
            case 15:
                dk3Var.getMessagesController().v4(0L, "SETUP_LOGIN_EMAIL");
                return;
            case 16:
                jh5 jh5Var = dk3Var.r0;
                if (jh5Var != null) {
                    jh5Var.f(true);
                }
                dk3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            case 17:
                dk3Var.f0[0].a.requestLayout();
                ui3 ui3Var = dk3Var.H3;
                if (ui3Var != null && (ui3Var.getFragment() instanceof k2c)) {
                    k2cVar = (k2c) dk3Var.H3.getFragment();
                } else {
                    k2cVar = null;
                }
                if (k2cVar != null) {
                    k2cVar.B0();
                }
                dk3Var.b3(false);
                dk3Var.n5();
                kj3 kj3Var2 = dk3Var.D0;
                if (kj3Var2 != null) {
                    kj3Var2.invalidate();
                    return;
                }
                return;
            case 18:
                dk3Var.x5();
                return;
            default:
                w21.e();
                dk3Var.presentFragment(new SessionsActivity(0));
                return;
        }
    }
}

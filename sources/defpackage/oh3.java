package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;
public final class oh3 implements Runnable {
    public final byte a;
    public final gk3 b;

    public oh3(gk3 gk3Var, byte b) {
        this.a = b;
        this.b = gk3Var;
    }

    @Override
    public final void run() {
        r3c r3cVar;
        byte b = this.a;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                gk3Var.fragmentView.dispatchTouchEvent(hl.S());
                return;
            case 1:
                gk3Var.presentFragment(new ThemeActivity(1));
                return;
            case 2:
                gk3Var.getMessagesController().W4(gk3Var.w3(), false);
                return;
            case 3:
                if (LaunchActivity.Q() != null) {
                    gk3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            case 4:
                fk3[] fk3VarArr = gk3Var.f0;
                if (fk3VarArr != null) {
                    for (fk3 fk3Var : fk3VarArr) {
                        fk3Var.a.requestLayout();
                    }
                }
                gk3Var.n5();
                View view = gk3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 5:
                mj3 mj3Var = gk3Var.D0;
                if (mj3Var != null && mj3Var.B0) {
                    mj3Var.S(false);
                    return;
                }
                gk3Var.Y.r.getText().clear();
                hl.u1(gk3Var.Y.r);
                gk3Var.Y.r.clearFocus();
                gk3Var.Z.b(false);
                return;
            case 6:
                if (gk3Var.T0 != 10) {
                    gk3Var.A3(false);
                }
                if (gk3Var.M && gk3Var.u3().H()) {
                    gk3Var.F0.h();
                    return;
                } else {
                    gk3Var.Q4(true, true);
                    return;
                }
            case 7:
                ha2 ha2Var = gk3Var.A1;
                if (ha2Var != null) {
                    ha2Var.d();
                }
                gk3Var.N2();
                gk3Var.O2();
                pi3 pi3Var = gk3Var.E1;
                if (pi3Var != null) {
                    pi3Var.setTranslationY(-gk3Var.w.d());
                    return;
                }
                return;
            case 8:
                gk3Var.v4();
                return;
            case 9:
                gk3Var.T3();
                return;
            case 10:
                gk3Var.getNotificationCenter().k(24, new Object[0]);
                return;
            case 11:
                gk3Var.h3();
                return;
            case 12:
                gk3Var.p5();
                return;
            case 13:
                gk3Var.P3();
                return;
            case 14:
                gk3Var.K3();
                return;
            case 15:
                gk3Var.getMessagesController().v4(0L, "SETUP_LOGIN_EMAIL");
                return;
            case 16:
                ni5 ni5Var = gk3Var.r0;
                if (ni5Var != null) {
                    ni5Var.f(true);
                }
                gk3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            case 17:
                gk3Var.f0[0].a.requestLayout();
                xi3 xi3Var = gk3Var.H3;
                if (xi3Var != null && (xi3Var.getFragment() instanceof r3c)) {
                    r3cVar = (r3c) gk3Var.H3.getFragment();
                } else {
                    r3cVar = null;
                }
                if (r3cVar != null) {
                    r3cVar.B0();
                }
                gk3Var.b3(false);
                gk3Var.n5();
                mj3 mj3Var2 = gk3Var.D0;
                if (mj3Var2 != null) {
                    mj3Var2.invalidate();
                    return;
                }
                return;
            case 18:
                gk3Var.x5();
                return;
            default:
                w21.e();
                gk3Var.presentFragment(new SessionsActivity(0));
                return;
        }
    }
}

package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;
public final class pn3 implements Runnable {
    public final byte a;
    public final eq3 b;

    public pn3(eq3 eq3Var, byte b) {
        this.a = b;
        this.b = eq3Var;
    }

    @Override
    public final void run() {
        gjc gjcVar;
        byte b = this.a;
        eq3 eq3Var = this.b;
        switch (b) {
            case 0:
                eq3Var.fragmentView.dispatchTouchEvent(cn.S());
                return;
            case 1:
                eq3Var.presentFragment(new ThemeActivity(1));
                return;
            case 2:
                eq3Var.getMessagesController().c5(eq3Var.E3(), false);
                return;
            case 3:
                if (LaunchActivity.R() != null) {
                    eq3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            case 4:
                dq3[] dq3VarArr = eq3Var.i0;
                if (dq3VarArr != null) {
                    for (dq3 dq3Var : dq3VarArr) {
                        dq3Var.a.requestLayout();
                    }
                }
                eq3Var.w5();
                View view = eq3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 5:
                lp3 lp3Var = eq3Var.G0;
                if (lp3Var != null && lp3Var.E0) {
                    lp3Var.R(false);
                    return;
                }
                eq3Var.b0.r.getText().clear();
                cn.x1(eq3Var.b0.r);
                eq3Var.b0.r.clearFocus();
                eq3Var.c0.b(false);
                return;
            case 6:
                if (eq3Var.W0 != 10) {
                    eq3Var.I3(false);
                }
                if (eq3Var.P && eq3Var.C3().H()) {
                    eq3Var.I0.h();
                    return;
                } else {
                    eq3Var.Z4(true, true);
                    return;
                }
            case 7:
                de2 de2Var = eq3Var.D1;
                if (de2Var != null) {
                    de2Var.d();
                }
                eq3Var.V2();
                eq3Var.W2();
                oo3 oo3Var = eq3Var.H1;
                if (oo3Var != null) {
                    oo3Var.setTranslationY(-eq3Var.w.d());
                    return;
                }
                return;
            case 8:
                eq3Var.E4();
                return;
            case 9:
                eq3Var.c4();
                return;
            case 10:
                eq3Var.getNotificationCenter().k(24, new Object[0]);
                return;
            case 11:
                eq3Var.p3();
                return;
            case 12:
                eq3Var.y5();
                return;
            case 13:
                eq3Var.Y3();
                return;
            case 14:
                eq3Var.T3();
                return;
            case 15:
                eq3Var.getMessagesController().B4(0L, "SETUP_LOGIN_EMAIL");
                return;
            case 16:
                ss5 ss5Var = eq3Var.u0;
                if (ss5Var != null) {
                    ss5Var.f(true);
                }
                eq3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            case 17:
                eq3Var.i0[0].a.requestLayout();
                wo3 wo3Var = eq3Var.K3;
                if (wo3Var != null && (wo3Var.getFragment() instanceof gjc)) {
                    gjcVar = (gjc) eq3Var.K3.getFragment();
                } else {
                    gjcVar = null;
                }
                if (gjcVar != null) {
                    gjcVar.K0();
                }
                eq3Var.j3(false);
                eq3Var.w5();
                lp3 lp3Var2 = eq3Var.G0;
                if (lp3Var2 != null) {
                    lp3Var2.invalidate();
                    return;
                }
                return;
            case 18:
                eq3Var.G5();
                return;
            default:
                u51.e();
                eq3Var.presentFragment(new SessionsActivity(0));
                return;
        }
    }
}

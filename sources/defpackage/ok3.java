package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;
public final class ok3 implements Runnable {
    public final byte a;
    public final an3 b;

    public ok3(an3 an3Var, byte b) {
        this.a = b;
        this.b = an3Var;
    }

    @Override
    public final void run() {
        xxe xxeVar;
        byte b = this.a;
        an3 an3Var = this.b;
        switch (b) {
            case 0:
                an3Var.fragmentView.dispatchTouchEvent(nm.S());
                return;
            case 1:
                an3Var.presentFragment(new ThemeActivity(1));
                return;
            case 2:
                an3Var.getMessagesController().b5(an3Var.E3(), false);
                return;
            case 3:
                if (LaunchActivity.R() != null) {
                    an3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            case 4:
                zm3[] zm3VarArr = an3Var.i0;
                if (zm3VarArr != null) {
                    for (zm3 zm3Var : zm3VarArr) {
                        zm3Var.a.requestLayout();
                    }
                }
                an3Var.w5();
                View view = an3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 5:
                im3 im3Var = an3Var.G0;
                if (im3Var != null && im3Var.E0) {
                    im3Var.R(false);
                    return;
                }
                an3Var.b0.r.getText().clear();
                nm.x1(an3Var.b0.r);
                an3Var.b0.r.clearFocus();
                an3Var.c0.b(false);
                return;
            case 6:
                if (an3Var.W0 != 10) {
                    an3Var.I3(false);
                }
                if (an3Var.P && an3Var.C3().H()) {
                    an3Var.I0.h();
                    return;
                } else {
                    an3Var.Z4(true, true);
                    return;
                }
            case 7:
                ub2 ub2Var = an3Var.D1;
                if (ub2Var != null) {
                    ub2Var.d();
                }
                an3Var.V2();
                an3Var.W2();
                ml3 ml3Var = an3Var.H1;
                if (ml3Var != null) {
                    ml3Var.setTranslationY(-an3Var.w.d());
                    return;
                }
                return;
            case 8:
                an3Var.E4();
                return;
            case 9:
                an3Var.c4();
                return;
            case 10:
                an3Var.getNotificationCenter().k(24, new Object[0]);
                return;
            case 11:
                an3Var.p3();
                return;
            case 12:
                an3Var.y5();
                return;
            case 13:
                an3Var.Y3();
                return;
            case 14:
                an3Var.T3();
                return;
            case 15:
                an3Var.getMessagesController().A4(0L, "SETUP_LOGIN_EMAIL");
                return;
            case 16:
                an5 an5Var = an3Var.u0;
                if (an5Var != null) {
                    an5Var.f(true);
                }
                an3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            case 17:
                an3Var.i0[0].a.requestLayout();
                ul3 ul3Var = an3Var.K3;
                if (ul3Var != null && (ul3Var.getFragment() instanceof xxe)) {
                    xxeVar = (xxe) an3Var.K3.getFragment();
                } else {
                    xxeVar = null;
                }
                if (xxeVar != null) {
                    xxeVar.K0();
                }
                an3Var.j3(false);
                an3Var.w5();
                im3 im3Var2 = an3Var.G0;
                if (im3Var2 != null) {
                    im3Var2.invalidate();
                    return;
                }
                return;
            case 18:
                an3Var.G5();
                return;
            default:
                o41.e();
                an3Var.presentFragment(new SessionsActivity(0));
                return;
        }
    }
}

package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;
public final class lj3 implements Runnable {
    public final byte a;
    public final bm3 b;

    public lj3(bm3 bm3Var, byte b) {
        this.a = b;
        this.b = bm3Var;
    }

    @Override
    public final void run() {
        f8c f8cVar;
        byte b = this.a;
        bm3 bm3Var = this.b;
        switch (b) {
            case 0:
                bm3Var.fragmentView.dispatchTouchEvent(bm.S());
                return;
            case 1:
                bm3Var.presentFragment(new ThemeActivity(1));
                return;
            case 2:
                bm3Var.getMessagesController().X4(bm3Var.w3(), false);
                return;
            case 3:
                if (LaunchActivity.Q() != null) {
                    bm3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            case 4:
                am3[] am3VarArr = bm3Var.f0;
                if (am3VarArr != null) {
                    for (am3 am3Var : am3VarArr) {
                        am3Var.a.requestLayout();
                    }
                }
                bm3Var.o5();
                View view = bm3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 5:
                il3 il3Var = bm3Var.D0;
                if (il3Var != null && il3Var.B0) {
                    il3Var.R(false);
                    return;
                }
                bm3Var.Y.r.getText().clear();
                bm.w1(bm3Var.Y.r);
                bm3Var.Y.r.clearFocus();
                bm3Var.Z.b(false);
                return;
            case 6:
                if (bm3Var.T0 != 10) {
                    bm3Var.A3(false);
                }
                if (bm3Var.M && bm3Var.u3().H()) {
                    bm3Var.F0.h();
                    return;
                } else {
                    bm3Var.R4(true, true);
                    return;
                }
            case 7:
                yb2 yb2Var = bm3Var.A1;
                if (yb2Var != null) {
                    yb2Var.d();
                }
                bm3Var.N2();
                bm3Var.O2();
                lk3 lk3Var = bm3Var.E1;
                if (lk3Var != null) {
                    lk3Var.setTranslationY(-bm3Var.w.d());
                    return;
                }
                return;
            case 8:
                bm3Var.w4();
                return;
            case 9:
                bm3Var.U3();
                return;
            case 10:
                bm3Var.getNotificationCenter().k(24, new Object[0]);
                return;
            case 11:
                bm3Var.h3();
                return;
            case 12:
                bm3Var.q5();
                return;
            case 13:
                bm3Var.Q3();
                return;
            case 14:
                bm3Var.L3();
                return;
            case 15:
                bm3Var.getMessagesController().w4(0L, "SETUP_LOGIN_EMAIL");
                return;
            case 16:
                yl5 yl5Var = bm3Var.r0;
                if (yl5Var != null) {
                    yl5Var.f(true);
                }
                bm3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            case 17:
                bm3Var.f0[0].a.requestLayout();
                tk3 tk3Var = bm3Var.H3;
                if (tk3Var != null && (tk3Var.getFragment() instanceof f8c)) {
                    f8cVar = (f8c) bm3Var.H3.getFragment();
                } else {
                    f8cVar = null;
                }
                if (f8cVar != null) {
                    f8cVar.C0();
                }
                bm3Var.b3(false);
                bm3Var.o5();
                il3 il3Var2 = bm3Var.D0;
                if (il3Var2 != null) {
                    il3Var2.invalidate();
                    return;
                }
                return;
            case 18:
                bm3Var.y5();
                return;
            default:
                e41.e();
                bm3Var.presentFragment(new SessionsActivity(0));
                return;
        }
    }
}

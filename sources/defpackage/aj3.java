package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;
public final class aj3 implements Runnable {
    public final byte a;
    public final rl3 b;

    public aj3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
    }

    @Override
    public final void run() {
        f7c f7cVar;
        byte b = this.a;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                rl3Var.fragmentView.dispatchTouchEvent(pl.S());
                return;
            case 1:
                rl3Var.presentFragment(new ThemeActivity(1));
                return;
            case 2:
                rl3Var.getMessagesController().X4(rl3Var.x3(), false);
                return;
            case 3:
                if (LaunchActivity.Q() != null) {
                    rl3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            case 4:
                ql3[] ql3VarArr = rl3Var.f0;
                if (ql3VarArr != null) {
                    for (ql3 ql3Var : ql3VarArr) {
                        ql3Var.a.requestLayout();
                    }
                }
                rl3Var.o5();
                View view = rl3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 5:
                yk3 yk3Var = rl3Var.D0;
                if (yk3Var != null && yk3Var.B0) {
                    yk3Var.Q(false);
                    return;
                }
                rl3Var.Y.r.getText().clear();
                pl.v1(rl3Var.Y.r);
                rl3Var.Y.r.clearFocus();
                rl3Var.Z.b(false);
                return;
            case 6:
                if (rl3Var.T0 != 10) {
                    rl3Var.B3(false);
                }
                if (rl3Var.M && rl3Var.v3().H()) {
                    rl3Var.F0.h();
                    return;
                } else {
                    rl3Var.R4(true, true);
                    return;
                }
            case 7:
                ob2 ob2Var = rl3Var.A1;
                if (ob2Var != null) {
                    ob2Var.d();
                }
                rl3Var.O2();
                rl3Var.P2();
                bk3 bk3Var = rl3Var.E1;
                if (bk3Var != null) {
                    bk3Var.setTranslationY(-rl3Var.w.d());
                    return;
                }
                return;
            case 8:
                rl3Var.w4();
                return;
            case 9:
                rl3Var.U3();
                return;
            case 10:
                rl3Var.getNotificationCenter().k(24, new Object[0]);
                return;
            case 11:
                rl3Var.i3();
                return;
            case 12:
                rl3Var.q5();
                return;
            case 13:
                rl3Var.Q3();
                return;
            case 14:
                rl3Var.L3();
                return;
            case 15:
                rl3Var.getMessagesController().w4(0L, "SETUP_LOGIN_EMAIL");
                return;
            case 16:
                ok5 ok5Var = rl3Var.r0;
                if (ok5Var != null) {
                    ok5Var.f(true);
                }
                rl3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            case 17:
                rl3Var.f0[0].a.requestLayout();
                jk3 jk3Var = rl3Var.H3;
                if (jk3Var != null && (jk3Var.getFragment() instanceof f7c)) {
                    f7cVar = (f7c) rl3Var.H3.getFragment();
                } else {
                    f7cVar = null;
                }
                if (f7cVar != null) {
                    f7cVar.C0();
                }
                rl3Var.c3(false);
                rl3Var.o5();
                yk3 yk3Var2 = rl3Var.D0;
                if (yk3Var2 != null) {
                    yk3Var2.invalidate();
                    return;
                }
                return;
            case 18:
                rl3Var.y5();
                return;
            default:
                u31.e();
                rl3Var.presentFragment(new SessionsActivity(0));
                return;
        }
    }
}

package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;
public final class bj3 implements Runnable {
    public final byte a;
    public final sl3 b;

    public bj3(sl3 sl3Var, byte b) {
        this.a = b;
        this.b = sl3Var;
    }

    @Override
    public final void run() {
        r5c r5cVar;
        byte b = this.a;
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                sl3Var.fragmentView.dispatchTouchEvent(pl.S());
                return;
            case 1:
                sl3Var.presentFragment(new ThemeActivity(1));
                return;
            case 2:
                sl3Var.getMessagesController().X4(sl3Var.x3(), false);
                return;
            case 3:
                if (LaunchActivity.Q() != null) {
                    sl3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            case 4:
                rl3[] rl3VarArr = sl3Var.f0;
                if (rl3VarArr != null) {
                    for (rl3 rl3Var : rl3VarArr) {
                        rl3Var.a.requestLayout();
                    }
                }
                sl3Var.o5();
                View view = sl3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 5:
                zk3 zk3Var = sl3Var.D0;
                if (zk3Var != null && zk3Var.B0) {
                    zk3Var.Q(false);
                    return;
                }
                sl3Var.Y.r.getText().clear();
                pl.v1(sl3Var.Y.r);
                sl3Var.Y.r.clearFocus();
                sl3Var.Z.b(false);
                return;
            case 6:
                if (sl3Var.T0 != 10) {
                    sl3Var.B3(false);
                }
                if (sl3Var.M && sl3Var.v3().H()) {
                    sl3Var.F0.h();
                    return;
                } else {
                    sl3Var.R4(true, true);
                    return;
                }
            case 7:
                pb2 pb2Var = sl3Var.A1;
                if (pb2Var != null) {
                    pb2Var.d();
                }
                sl3Var.O2();
                sl3Var.P2();
                ck3 ck3Var = sl3Var.E1;
                if (ck3Var != null) {
                    ck3Var.setTranslationY(-sl3Var.w.d());
                    return;
                }
                return;
            case 8:
                sl3Var.w4();
                return;
            case 9:
                sl3Var.U3();
                return;
            case 10:
                sl3Var.getNotificationCenter().k(24, new Object[0]);
                return;
            case 11:
                sl3Var.i3();
                return;
            case 12:
                sl3Var.q5();
                return;
            case 13:
                sl3Var.Q3();
                return;
            case 14:
                sl3Var.L3();
                return;
            case 15:
                sl3Var.getMessagesController().w4(0L, "SETUP_LOGIN_EMAIL");
                return;
            case 16:
                gk5 gk5Var = sl3Var.r0;
                if (gk5Var != null) {
                    gk5Var.f(true);
                }
                sl3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            case 17:
                sl3Var.f0[0].a.requestLayout();
                kk3 kk3Var = sl3Var.H3;
                if (kk3Var != null && (kk3Var.getFragment() instanceof r5c)) {
                    r5cVar = (r5c) sl3Var.H3.getFragment();
                } else {
                    r5cVar = null;
                }
                if (r5cVar != null) {
                    r5cVar.C0();
                }
                sl3Var.c3(false);
                sl3Var.o5();
                zk3 zk3Var2 = sl3Var.D0;
                if (zk3Var2 != null) {
                    zk3Var2.invalidate();
                    return;
                }
                return;
            case 18:
                sl3Var.y5();
                return;
            default:
                u31.e();
                sl3Var.presentFragment(new SessionsActivity(0));
                return;
        }
    }
}

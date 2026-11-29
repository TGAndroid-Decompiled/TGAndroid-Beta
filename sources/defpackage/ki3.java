package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;
public final class ki3 implements Runnable {
    public final byte a;
    public final bl3 b;

    public ki3(bl3 bl3Var, byte b) {
        this.a = b;
        this.b = bl3Var;
    }

    @Override
    public final void run() {
        u2c u2cVar;
        byte b = this.a;
        bl3 bl3Var = this.b;
        switch (b) {
            case 0:
                bl3Var.fragmentView.dispatchTouchEvent(hm.R());
                return;
            case 1:
                bl3Var.presentFragment(new ThemeActivity(1));
                return;
            case 2:
                bl3Var.getMessagesController().X4(bl3Var.x3(), false);
                return;
            case 3:
                if (LaunchActivity.Q() != null) {
                    bl3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            case 4:
                al3[] al3VarArr = bl3Var.f0;
                if (al3VarArr != null) {
                    for (al3 al3Var : al3VarArr) {
                        al3Var.a.requestLayout();
                    }
                }
                bl3Var.o5();
                View view = bl3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 5:
                hk3 hk3Var = bl3Var.D0;
                if (hk3Var != null && hk3Var.B0) {
                    hk3Var.S(false);
                    return;
                }
                bl3Var.Y.r.getText().clear();
                hm.t1(bl3Var.Y.r);
                bl3Var.Y.r.clearFocus();
                bl3Var.Z.b(false);
                return;
            case 6:
                if (bl3Var.T0 != 10) {
                    bl3Var.B3(false);
                }
                if (bl3Var.M && bl3Var.v3().H()) {
                    bl3Var.F0.h();
                    return;
                } else {
                    bl3Var.R4(true, true);
                    return;
                }
            case 7:
                db2 db2Var = bl3Var.A1;
                if (db2Var != null) {
                    db2Var.d();
                }
                bl3Var.O2();
                bl3Var.P2();
                kj3 kj3Var = bl3Var.E1;
                if (kj3Var != null) {
                    kj3Var.setTranslationY(-bl3Var.w.d());
                    return;
                }
                return;
            case 8:
                bl3Var.w4();
                return;
            case 9:
                bl3Var.U3();
                return;
            case 10:
                bl3Var.getNotificationCenter().k(24, new Object[0]);
                return;
            case 11:
                bl3Var.i3();
                return;
            case 12:
                bl3Var.q5();
                return;
            case 13:
                bl3Var.Q3();
                return;
            case 14:
                bl3Var.L3();
                return;
            case 15:
                bl3Var.getMessagesController().w4(0L, "SETUP_LOGIN_EMAIL");
                return;
            case 16:
                ei5 ei5Var = bl3Var.r0;
                if (ei5Var != null) {
                    ei5Var.f(true);
                }
                bl3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            case 17:
                bl3Var.f0[0].a.requestLayout();
                sj3 sj3Var = bl3Var.H3;
                if (sj3Var != null && (sj3Var.getFragment() instanceof u2c)) {
                    u2cVar = (u2c) bl3Var.H3.getFragment();
                } else {
                    u2cVar = null;
                }
                if (u2cVar != null) {
                    u2cVar.C0();
                }
                bl3Var.c3(false);
                bl3Var.o5();
                hk3 hk3Var2 = bl3Var.D0;
                if (hk3Var2 != null) {
                    hk3Var2.invalidate();
                    return;
                }
                return;
            case 18:
                bl3Var.y5();
                return;
            default:
                v31.e();
                bl3Var.presentFragment(new SessionsActivity(0));
                return;
        }
    }
}

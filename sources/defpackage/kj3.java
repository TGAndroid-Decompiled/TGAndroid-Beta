package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;
public final class kj3 implements Runnable {
    public final byte a;
    public final am3 b;

    public kj3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
    }

    @Override
    public final void run() {
        z7c z7cVar;
        byte b = this.a;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                am3Var.fragmentView.dispatchTouchEvent(am.S());
                return;
            case 1:
                am3Var.presentFragment(new ThemeActivity(1));
                return;
            case 2:
                am3Var.getMessagesController().X4(am3Var.x3(), false);
                return;
            case 3:
                if (LaunchActivity.Q() != null) {
                    am3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            case 4:
                zl3[] zl3VarArr = am3Var.f0;
                if (zl3VarArr != null) {
                    for (zl3 zl3Var : zl3VarArr) {
                        zl3Var.a.requestLayout();
                    }
                }
                am3Var.p5();
                View view = am3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 5:
                hl3 hl3Var = am3Var.D0;
                if (hl3Var != null && hl3Var.B0) {
                    hl3Var.Q(false);
                    return;
                }
                am3Var.Y.r.getText().clear();
                am.w1(am3Var.Y.r);
                am3Var.Y.r.clearFocus();
                am3Var.Z.b(false);
                return;
            case 6:
                if (am3Var.T0 != 10) {
                    am3Var.B3(false);
                }
                if (am3Var.M && am3Var.v3().H()) {
                    am3Var.F0.h();
                    return;
                } else {
                    am3Var.S4(true, true);
                    return;
                }
            case 7:
                wb2 wb2Var = am3Var.A1;
                if (wb2Var != null) {
                    wb2Var.d();
                }
                am3Var.O2();
                am3Var.P2();
                kk3 kk3Var = am3Var.E1;
                if (kk3Var != null) {
                    kk3Var.setTranslationY(-am3Var.w.d());
                    return;
                }
                return;
            case 8:
                am3Var.x4();
                return;
            case 9:
                am3Var.V3();
                return;
            case 10:
                am3Var.getNotificationCenter().k(24, new Object[0]);
                return;
            case 11:
                am3Var.i3();
                return;
            case 12:
                am3Var.r5();
                return;
            case 13:
                am3Var.R3();
                return;
            case 14:
                am3Var.M3();
                return;
            case 15:
                am3Var.getMessagesController().w4(0L, "SETUP_LOGIN_EMAIL");
                return;
            case 16:
                xl5 xl5Var = am3Var.r0;
                if (xl5Var != null) {
                    xl5Var.f(true);
                }
                am3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            case 17:
                am3Var.f0[0].a.requestLayout();
                sk3 sk3Var = am3Var.H3;
                if (sk3Var != null && (sk3Var.getFragment() instanceof z7c)) {
                    z7cVar = (z7c) am3Var.H3.getFragment();
                } else {
                    z7cVar = null;
                }
                if (z7cVar != null) {
                    z7cVar.D0();
                }
                am3Var.c3(false);
                am3Var.p5();
                hl3 hl3Var2 = am3Var.D0;
                if (hl3Var2 != null) {
                    hl3Var2.invalidate();
                    return;
                }
                return;
            case 18:
                am3Var.z5();
                return;
            default:
                e41.e();
                am3Var.presentFragment(new SessionsActivity(0));
                return;
        }
    }
}

package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;
public final class kn3 implements Runnable {
    public final byte a;
    public final zp3 b;

    public kn3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override
    public final void run() {
        u3e u3eVar;
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                zp3Var.fragmentView.dispatchTouchEvent(an.S());
                return;
            case 1:
                zp3Var.presentFragment(new ThemeActivity(1));
                return;
            case 2:
                zp3Var.getMessagesController().d5(zp3Var.E3(), false);
                return;
            case 3:
                if (LaunchActivity.R() != null) {
                    zp3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            case 4:
                yp3[] yp3VarArr = zp3Var.i0;
                if (yp3VarArr != null) {
                    for (yp3 yp3Var : yp3VarArr) {
                        yp3Var.a.requestLayout();
                    }
                }
                zp3Var.w5();
                View view = zp3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 5:
                gp3 gp3Var = zp3Var.G0;
                if (gp3Var != null && gp3Var.E0) {
                    gp3Var.R(false);
                    return;
                }
                zp3Var.b0.r.getText().clear();
                an.x1(zp3Var.b0.r);
                zp3Var.b0.r.clearFocus();
                zp3Var.c0.b(false);
                return;
            case 6:
                if (zp3Var.W0 != 10) {
                    zp3Var.I3(false);
                }
                if (zp3Var.P && zp3Var.C3().H()) {
                    zp3Var.I0.h();
                    return;
                } else {
                    zp3Var.Z4(true, true);
                    return;
                }
            case 7:
                wd2 wd2Var = zp3Var.D1;
                if (wd2Var != null) {
                    wd2Var.d();
                }
                zp3Var.V2();
                zp3Var.W2();
                jo3 jo3Var = zp3Var.H1;
                if (jo3Var != null) {
                    jo3Var.setTranslationY(-zp3Var.w.d());
                    return;
                }
                return;
            case 8:
                zp3Var.E4();
                return;
            case 9:
                zp3Var.c4();
                return;
            case 10:
                zp3Var.getNotificationCenter().k(24, new Object[0]);
                return;
            case 11:
                zp3Var.p3();
                return;
            case 12:
                zp3Var.y5();
                return;
            case 13:
                zp3Var.Y3();
                return;
            case 14:
                zp3Var.T3();
                return;
            case 15:
                zp3Var.getMessagesController().C4(0L, "SETUP_LOGIN_EMAIL");
                return;
            case 16:
                ns5 ns5Var = zp3Var.u0;
                if (ns5Var != null) {
                    ns5Var.f(true);
                }
                zp3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            case 17:
                zp3Var.i0[0].a.requestLayout();
                ro3 ro3Var = zp3Var.K3;
                if (ro3Var != null && (ro3Var.getFragment() instanceof u3e)) {
                    u3eVar = (u3e) zp3Var.K3.getFragment();
                } else {
                    u3eVar = null;
                }
                if (u3eVar != null) {
                    u3eVar.K0();
                }
                zp3Var.j3(false);
                zp3Var.w5();
                gp3 gp3Var2 = zp3Var.G0;
                if (gp3Var2 != null) {
                    gp3Var2.invalidate();
                    return;
                }
                return;
            case 18:
                zp3Var.G5();
                return;
            default:
                q51.e();
                zp3Var.presentFragment(new SessionsActivity(0));
                return;
        }
    }
}

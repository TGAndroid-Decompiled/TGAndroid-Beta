package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;
public final class nk3 implements Runnable {
    public final byte a;
    public final zm3 b;

    public nk3(zm3 zm3Var, byte b) {
        this.a = b;
        this.b = zm3Var;
    }

    @Override
    public final void run() {
        uue uueVar;
        byte b = this.a;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                zm3Var.fragmentView.dispatchTouchEvent(nm.S());
                return;
            case 1:
                zm3Var.presentFragment(new ThemeActivity(1));
                return;
            case 2:
                zm3Var.getMessagesController().d5(zm3Var.E3(), false);
                return;
            case 3:
                if (LaunchActivity.R() != null) {
                    zm3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            case 4:
                ym3[] ym3VarArr = zm3Var.i0;
                if (ym3VarArr != null) {
                    for (ym3 ym3Var : ym3VarArr) {
                        ym3Var.a.requestLayout();
                    }
                }
                zm3Var.w5();
                View view = zm3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 5:
                hm3 hm3Var = zm3Var.G0;
                if (hm3Var != null && hm3Var.E0) {
                    hm3Var.R(false);
                    return;
                }
                zm3Var.b0.r.getText().clear();
                nm.x1(zm3Var.b0.r);
                zm3Var.b0.r.clearFocus();
                zm3Var.c0.b(false);
                return;
            case 6:
                if (zm3Var.W0 != 10) {
                    zm3Var.I3(false);
                }
                if (zm3Var.P && zm3Var.C3().H()) {
                    zm3Var.I0.h();
                    return;
                } else {
                    zm3Var.Z4(true, true);
                    return;
                }
            case 7:
                tb2 tb2Var = zm3Var.D1;
                if (tb2Var != null) {
                    tb2Var.d();
                }
                zm3Var.V2();
                zm3Var.W2();
                ll3 ll3Var = zm3Var.H1;
                if (ll3Var != null) {
                    ll3Var.setTranslationY(-zm3Var.w.d());
                    return;
                }
                return;
            case 8:
                zm3Var.E4();
                return;
            case 9:
                zm3Var.c4();
                return;
            case 10:
                zm3Var.getNotificationCenter().k(24, new Object[0]);
                return;
            case 11:
                zm3Var.p3();
                return;
            case 12:
                zm3Var.y5();
                return;
            case 13:
                zm3Var.Y3();
                return;
            case 14:
                zm3Var.T3();
                return;
            case 15:
                zm3Var.getMessagesController().C4(0L, "SETUP_LOGIN_EMAIL");
                return;
            case 16:
                ym5 ym5Var = zm3Var.u0;
                if (ym5Var != null) {
                    ym5Var.f(true);
                }
                zm3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            case 17:
                zm3Var.i0[0].a.requestLayout();
                tl3 tl3Var = zm3Var.K3;
                if (tl3Var != null && (tl3Var.getFragment() instanceof uue)) {
                    uueVar = (uue) zm3Var.K3.getFragment();
                } else {
                    uueVar = null;
                }
                if (uueVar != null) {
                    uueVar.K0();
                }
                zm3Var.j3(false);
                zm3Var.w5();
                hm3 hm3Var2 = zm3Var.G0;
                if (hm3Var2 != null) {
                    hm3Var2.invalidate();
                    return;
                }
                return;
            case 18:
                zm3Var.G5();
                return;
            default:
                n41.e();
                zm3Var.presentFragment(new SessionsActivity(0));
                return;
        }
    }
}

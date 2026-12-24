package defpackage;

import android.os.SystemClock;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class hq1 implements Runnable {
    public final byte a;
    public final yx1 b;

    public hq1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override
    public final void run() {
        c8 c8Var;
        ws5 ws5Var;
        byte b = this.a;
        boolean z = true;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                yx1Var.Ya = null;
                yx1Var.Xa = -1;
                View view = yx1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    return;
                }
                return;
            case 1:
                yx1Var.getClass();
                ef efVar = new ef(3, yx1Var.Ma, yx1Var.getParentActivity());
                yx1Var.yc = efVar;
                efVar.setOnShowListener(new to1(yx1Var, (byte) 1));
                yx1Var.yc.setOnCancelListener(yx1Var.Ua);
                yx1Var.yc.r(500L);
                return;
            case 2:
                yx1Var.G9();
                return;
            case 3:
                yx1Var.C1.d(true);
                return;
            case 4:
                yx1Var.bd(false);
                return;
            case 5:
                yx1Var.f5();
                return;
            case 6:
                yx1Var.c6 = null;
                yx1Var.K6();
                return;
            case 7:
                yx1Var.c6 = null;
                yx1Var.K6();
                return;
            case 8:
                yx1Var.a = (yx1Var.a + 1) % 3;
                return;
            case 9:
                yx1Var.b = !yx1Var.b;
                return;
            case 10:
                yx1Var.Tc(true);
                yx1Var.Md(true);
                d61.z(yx1Var, 4, 0, yx1Var.Ma).j();
                return;
            case 11:
                yx1Var.oc = null;
                return;
            case 12:
                lu1 lu1Var = yx1Var.e0;
                if (lu1Var != null && yx1Var.Vd != null) {
                    boolean Z0 = lu1Var.Z0();
                    lu1 lu1Var2 = yx1Var.e0;
                    if (Z0) {
                        lu1Var2.Q0(false);
                        cn.I3(yx1Var.Vd.a);
                        ((fp0) yx1Var.Vd.b.c).a(false, true);
                        return;
                    }
                    lu1Var2.M1(false, false, false);
                    yx1Var.e0.n2();
                    ((fp0) yx1Var.Vd.b.c).a(true, true);
                    return;
                }
                return;
            case 13:
                yx1Var.Qa();
                return;
            case 14:
                yx1Var.S5(true);
                return;
            case 15:
                yx1Var.S5(true);
                return;
            case 16:
                yx1Var.S5(false);
                z19 z19Var = new z19((e) yx1Var, 24, true);
                z19Var.q0 = false;
                z19Var.J0 = new ko1(yx1Var, (byte) 8);
                z19Var.show();
                return;
            case 17:
                yx1Var.E6(false, true, 0.0f);
                return;
            case 18:
                yx1Var.E6(false, true, 0.0f);
                return;
            case 19:
                yx1Var.T7();
                yx1Var.V7();
                yx1Var.J5();
                yx1Var.L5();
                return;
            case 20:
                yx1Var.gb = false;
                yx1Var.qd();
                return;
            case 21:
                yx1Var.H0.Q.clear();
                gw1 gw1Var = yx1Var.H0;
                gw1Var.P = false;
                gw1Var.J(true);
                yx1Var.Dc(false);
                return;
            case 22:
                yx1Var.E6(false, true, 0.0f);
                return;
            case 23:
                c8[] c8VarArr = yx1Var.s9;
                if (c8VarArr != null && c8VarArr.length > 0 && (c8Var = c8VarArr[0]) != null) {
                    c8Var.requestFocus();
                    yx1Var.s9[0].performAccessibilityAction(64, null);
                    yx1Var.s9[0].sendAccessibilityEvent(8);
                    return;
                }
                return;
            case 24:
                yx1Var.S5(true);
                ax2.v(null, 2131743416, d61.b0(yx1Var), 2131623982, 36);
                return;
            case 25:
                yx1Var.H0.Q.clear();
                gw1 gw1Var2 = yx1Var.H0;
                gw1Var2.P = false;
                gw1Var2.J(true);
                yx1Var.Dc(false);
                return;
            case 26:
                yx1Var.xd = 0;
                yx1Var.yd = false;
                yx1Var.E0.n1();
                return;
            case 27:
                ou1 ou1Var = yx1Var.k3;
                if ((ou1Var == null || ou1Var.getVisibility() != 0) && (ws5Var = yx1Var.P1) != null) {
                    ws5Var.y();
                    return;
                }
                return;
            case 28:
                yx1Var.C5();
                return;
            default:
                if (yx1Var.l6 == 0 || SystemClock.elapsedRealtime() < yx1Var.l6 + 150) {
                    z = false;
                }
                yx1Var.ud(0, z);
                return;
        }
    }
}

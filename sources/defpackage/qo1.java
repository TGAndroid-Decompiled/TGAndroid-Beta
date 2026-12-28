package defpackage;

import android.os.SystemClock;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class qo1 implements Runnable {
    public final byte a;
    public final yv1 b;

    public qo1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override
    public final void run() {
        a8 a8Var;
        ym5 ym5Var;
        byte b = this.a;
        boolean z = true;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.Za = null;
                yv1Var.Ya = -1;
                View view = yv1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    return;
                }
                return;
            case 1:
                yv1Var.getClass();
                ze zeVar = new ze(3, yv1Var.Na, yv1Var.getParentActivity());
                yv1Var.zc = zeVar;
                zeVar.setOnShowListener(new cn1(yv1Var, (byte) 1));
                yv1Var.zc.setOnCancelListener(yv1Var.Va);
                yv1Var.zc.r(500L);
                return;
            case 2:
                yv1Var.K9();
                return;
            case 3:
                yv1Var.C1.d(true);
                return;
            case 4:
                yv1Var.fd(false);
                return;
            case 5:
                yv1Var.g5();
                return;
            case 6:
                yv1Var.d6 = null;
                yv1Var.L6();
                return;
            case 7:
                yv1Var.d6 = null;
                yv1Var.L6();
                return;
            case 8:
                yv1Var.a = (yv1Var.a + 1) % 3;
                return;
            case 9:
                yv1Var.b = !yv1Var.b;
                return;
            case 10:
                yv1Var.Xc(true);
                yv1Var.Rd(true);
                u41.z(yv1Var, 4, 0, yv1Var.Na).j();
                return;
            case 11:
                yv1Var.pc = null;
                return;
            case 12:
                rs1 rs1Var = yv1Var.e0;
                if (rs1Var != null && yv1Var.Wd != null) {
                    boolean Z0 = rs1Var.Z0();
                    rs1 rs1Var2 = yv1Var.e0;
                    if (Z0) {
                        rs1Var2.Q0(false);
                        nm.J3(yv1Var.Wd.a);
                        ((fo0) yv1Var.Wd.b.c).a(false, true);
                        return;
                    }
                    rs1Var2.M1(false, false, false);
                    yv1Var.e0.n2();
                    ((fo0) yv1Var.Wd.b.c).a(true, true);
                    return;
                }
                return;
            case 13:
                yv1Var.Ua();
                return;
            case 14:
                yv1Var.T5(true);
                return;
            case 15:
                yv1Var.T5(true);
                return;
            case 16:
                yv1Var.T5(false);
                lt8 lt8Var = new lt8((e) yv1Var, 24, true);
                lt8Var.q0 = false;
                lt8Var.J0 = new tm1(yv1Var, (byte) 8);
                lt8Var.show();
                return;
            case 17:
                yv1Var.F6(false, true, 0.0f);
                return;
            case 18:
                yv1Var.H0.Q.clear();
                ku1 ku1Var = yv1Var.H0;
                ku1Var.P = false;
                ku1Var.J(true);
                yv1Var.Hc(false);
                return;
            case 19:
                yv1Var.W7();
                yv1Var.Y7();
                yv1Var.K5();
                yv1Var.M5();
                return;
            case 20:
                yv1Var.hb = false;
                yv1Var.vd();
                return;
            case 21:
                yv1Var.F6(false, true, 0.0f);
                return;
            case 22:
                a8[] a8VarArr = yv1Var.t9;
                if (a8VarArr != null && a8VarArr.length > 0 && (a8Var = a8VarArr[0]) != null) {
                    a8Var.requestFocus();
                    yv1Var.t9[0].performAccessibilityAction(64, null);
                    yv1Var.t9[0].sendAccessibilityEvent(8);
                    return;
                }
                return;
            case 23:
                yv1Var.F6(false, true, 0.0f);
                return;
            case 24:
                yv1Var.T5(true);
                du2.v(null, 2131743419, u41.b0(yv1Var), 2131623982, 36);
                return;
            case 25:
                yv1Var.H0.Q.clear();
                ku1 ku1Var2 = yv1Var.H0;
                ku1Var2.P = false;
                ku1Var2.J(true);
                yv1Var.Hc(false);
                return;
            case 26:
                yv1Var.yd = 0;
                yv1Var.zd = false;
                yv1Var.E0.n1();
                return;
            case 27:
                us1 us1Var = yv1Var.k3;
                if ((us1Var == null || us1Var.getVisibility() != 0) && (ym5Var = yv1Var.P1) != null) {
                    ym5Var.y();
                    return;
                }
                return;
            case 28:
                yv1Var.D5();
                return;
            default:
                if (yv1Var.m6 == 0 || SystemClock.elapsedRealtime() < yv1Var.m6 + 150) {
                    z = false;
                }
                yv1Var.zd(0, z);
                return;
        }
    }
}

package defpackage;

import android.os.SystemClock;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class so1 implements Runnable {
    public final byte a;
    public final yv1 b;

    public so1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override
    public final void run() {
        a8 a8Var;
        an5 an5Var;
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
                zeVar.setOnShowListener(new dn1(yv1Var, (byte) 1));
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
                yv1Var.g5();
                return;
            case 5:
                yv1Var.d6 = null;
                yv1Var.L6();
                return;
            case 6:
                yv1Var.d6 = null;
                yv1Var.L6();
                return;
            case 7:
                yv1Var.hd(false);
                return;
            case 8:
                yv1Var.a = (yv1Var.a + 1) % 3;
                return;
            case 9:
                yv1Var.b = !yv1Var.b;
                return;
            case 10:
                yv1Var.Zc(true);
                yv1Var.Td(true);
                v41.z(yv1Var, 4, 0, yv1Var.Na).j();
                return;
            case 11:
                yv1Var.pc = null;
                return;
            case 12:
                ts1 ts1Var = yv1Var.e0;
                if (ts1Var != null && yv1Var.Wd != null) {
                    boolean Z0 = ts1Var.Z0();
                    ts1 ts1Var2 = yv1Var.e0;
                    if (Z0) {
                        ts1Var2.Q0(false);
                        nm.J3(yv1Var.Wd.a);
                        ((fo0) yv1Var.Wd.b.c).a(false, true);
                        return;
                    }
                    ts1Var2.M1(false, false, false);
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
                dv8 dv8Var = new dv8((e) yv1Var, 24, true);
                dv8Var.q0 = false;
                dv8Var.J0 = new um1(yv1Var, (byte) 8);
                dv8Var.show();
                return;
            case 17:
                a8[] a8VarArr = yv1Var.t9;
                if (a8VarArr != null && a8VarArr.length > 0 && (a8Var = a8VarArr[0]) != null) {
                    a8Var.requestFocus();
                    yv1Var.t9[0].performAccessibilityAction(64, null);
                    yv1Var.t9[0].sendAccessibilityEvent(8);
                    return;
                }
                return;
            case 18:
                yv1Var.F6(false, true, 0.0f);
                return;
            case 19:
                yv1Var.F6(false, true, 0.0f);
                return;
            case 20:
                yv1Var.W7();
                yv1Var.Y7();
                yv1Var.K5();
                yv1Var.M5();
                return;
            case 21:
                yv1Var.hb = false;
                yv1Var.xd();
                return;
            case 22:
                yv1Var.H0.Q.clear();
                lu1 lu1Var = yv1Var.H0;
                lu1Var.P = false;
                lu1Var.J(true);
                yv1Var.Jc(false);
                return;
            case 23:
                yv1Var.F6(false, true, 0.0f);
                return;
            case 24:
                yv1Var.T5(true);
                eu2.v(null, 2131743385, v41.b0(yv1Var), 2131623982, 36);
                return;
            case 25:
                yv1Var.H0.Q.clear();
                lu1 lu1Var2 = yv1Var.H0;
                lu1Var2.P = false;
                lu1Var2.J(true);
                yv1Var.Jc(false);
                return;
            case 26:
                yv1Var.yd = 0;
                yv1Var.zd = false;
                yv1Var.E0.n1();
                return;
            case 27:
                ws1 ws1Var = yv1Var.k3;
                if ((ws1Var == null || ws1Var.getVisibility() != 0) && (an5Var = yv1Var.P1) != null) {
                    an5Var.y();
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
                yv1Var.Bd(0, z);
                return;
        }
    }
}

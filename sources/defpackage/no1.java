package defpackage;

import android.os.SystemClock;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class no1 implements Runnable {
    public final byte a;
    public final cw1 b;

    public no1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override
    public final void run() {
        a8 a8Var;
        gk5 gk5Var;
        byte b = this.a;
        boolean z = true;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                cw1Var.Y5 = null;
                cw1Var.D6();
                return;
            case 1:
                cw1Var.Y5 = null;
                cw1Var.D6();
                return;
            case 2:
                cw1Var.Oc(false);
                return;
            case 3:
                cw1Var.Z4();
                return;
            case 4:
                cw1Var.getClass();
                qd qdVar = new qd(3, cw1Var.Da, cw1Var.getParentActivity());
                cw1Var.ic = qdVar;
                qdVar.setOnShowListener(new um1(cw1Var, (byte) 1));
                cw1Var.ic.setOnCancelListener(cw1Var.La);
                cw1Var.ic.q(500L);
                return;
            case 5:
                cw1Var.a = (cw1Var.a + 1) % 3;
                return;
            case 6:
                cw1Var.b = !cw1Var.b;
                return;
            case 7:
                cw1Var.finishFragment();
                return;
            case 8:
                cw1Var.Gc(true);
                cw1Var.yd(true);
                c41.z(cw1Var, 4, 0, cw1Var.Da).j();
                return;
            case 9:
                cw1Var.ac = null;
                return;
            case 10:
                os1 os1Var = cw1Var.a0;
                if (os1Var != null && cw1Var.Fd != null) {
                    boolean T0 = os1Var.T0();
                    os1 os1Var2 = cw1Var.a0;
                    if (T0) {
                        os1Var2.M0(false);
                        pl.G3(cw1Var.Fd.a);
                        ((dn0) cw1Var.Fd.b.b).a(false, true);
                        return;
                    }
                    os1Var2.F1(false, false, false);
                    cw1Var.a0.g2();
                    ((dn0) cw1Var.Fd.b.b).a(true, true);
                    return;
                }
                return;
            case 11:
                cw1Var.Ja();
                return;
            case 12:
                cw1Var.M5(true);
                return;
            case 13:
                cw1Var.M5(true);
                return;
            case 14:
                cw1Var.M5(false);
                dq8 dq8Var = new dq8((e) cw1Var, 24, true);
                dq8Var.n0 = false;
                dq8Var.G0 = new nm1(cw1Var, (byte) 8);
                dq8Var.show();
                return;
            case 15:
                cw1Var.y6(false, true, 0.0f);
                return;
            case 16:
                cw1Var.y6(false, true, 0.0f);
                return;
            case 17:
                cw1Var.y6(false, true, 0.0f);
                return;
            case 18:
                cw1Var.N7();
                cw1Var.P7();
                cw1Var.D5();
                cw1Var.F5();
                return;
            case 19:
                cw1Var.D0.N.clear();
                lu1 lu1Var = cw1Var.D0;
                lu1Var.M = false;
                lu1Var.J(true);
                cw1Var.rc(false);
                return;
            case 20:
                a8[] a8VarArr = cw1Var.m9;
                if (a8VarArr != null && a8VarArr.length > 0 && (a8Var = a8VarArr[0]) != null) {
                    a8Var.requestFocus();
                    cw1Var.m9[0].performAccessibilityAction(64, null);
                    cw1Var.m9[0].sendAccessibilityEvent(8);
                    return;
                }
                return;
            case 21:
                cw1Var.M5(true);
                zt2.v(null, 2131743609, c41.b0(cw1Var), 2131623982, 36);
                return;
            case 22:
                cw1Var.D0.N.clear();
                lu1 lu1Var2 = cw1Var.D0;
                lu1Var2.M = false;
                lu1Var2.J(true);
                cw1Var.rc(false);
                return;
            case 23:
                cw1Var.hd = 0;
                cw1Var.id = false;
                cw1Var.A0.m1();
                return;
            case 24:
                cw1Var.Xa = false;
                cw1Var.cd();
                return;
            case 25:
                rs1 rs1Var = cw1Var.g3;
                if ((rs1Var == null || rs1Var.getVisibility() != 0) && (gk5Var = cw1Var.L1) != null) {
                    gk5Var.w();
                    return;
                }
                return;
            case 26:
                cw1Var.w5();
                return;
            case 27:
                if (cw1Var.h6 == 0 || SystemClock.elapsedRealtime() < cw1Var.h6 + 150) {
                    z = false;
                }
                cw1Var.gd(0, z);
                return;
            case 28:
                cw1Var.d6 = null;
                if (cw1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cw1Var.Da, cw1Var.getParentActivity());
                    boolean T = oe2.T(cw1Var.e);
                    qd qdVar2 = alertDialog$Builder.a;
                    if (T && !cw1Var.e.megagroup) {
                        qdVar2.U = qf6.M0(2131748831, null);
                        qdVar2.S = qf6.M0(2131748830, null);
                    } else {
                        qdVar2.U = qf6.M0(2131748829, null);
                        qdVar2.S = qf6.M0(2131748828, null);
                    }
                    alertDialog$Builder.j(qf6.M0(2131748827, null), new xp1(cw1Var, (byte) 3));
                    alertDialog$Builder.g(qf6.M0(2131752562, null), new xp1(cw1Var, (byte) 4));
                    cw1Var.showDialog(qdVar2);
                    return;
                }
                return;
            default:
                cw1Var.k5();
                return;
        }
    }
}

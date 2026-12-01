package defpackage;

import android.os.SystemClock;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class un1 implements Runnable {
    public final byte a;
    public final ov1 b;

    public un1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override
    public final void run() {
        a8 a8Var;
        kj5 kj5Var;
        byte b = this.a;
        boolean z = true;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.Nc(false);
                return;
            case 1:
                ov1Var.Y4();
                return;
            case 2:
                ov1Var.a = (ov1Var.a + 1) % 3;
                return;
            case 3:
                ov1Var.b = !ov1Var.b;
                return;
            case 4:
                ov1Var.Y5 = null;
                ov1Var.C6();
                return;
            case 5:
                ov1Var.Y5 = null;
                ov1Var.C6();
                return;
            case 6:
                ov1Var.getClass();
                hd hdVar = new hd(3, ov1Var.Da, ov1Var.getParentActivity());
                ov1Var.ic = hdVar;
                hdVar.setOnShowListener(new fm1(ov1Var, (byte) 1));
                ov1Var.ic.setOnCancelListener(ov1Var.La);
                ov1Var.ic.q(500L);
                return;
            case 7:
                ov1Var.finishFragment();
                return;
            case 8:
                ov1Var.Fc(true);
                ov1Var.wd(true);
                p31.z(ov1Var, 4, 0, ov1Var.Da).j();
                return;
            case 9:
                ov1Var.ac = null;
                return;
            case 10:
                as1 as1Var = ov1Var.a0;
                if (as1Var != null && ov1Var.Cd != null) {
                    boolean U0 = as1Var.U0();
                    as1 as1Var2 = ov1Var.a0;
                    if (U0) {
                        as1Var2.N0(false);
                        gl.F3(ov1Var.Cd.a);
                        ((qm0) ov1Var.Cd.b.b).a(false, true);
                        return;
                    }
                    as1Var2.G1(false, false, false);
                    ov1Var.a0.h2();
                    ((qm0) ov1Var.Cd.b.b).a(true, true);
                    return;
                }
                return;
            case 11:
                ov1Var.Ia();
                return;
            case 12:
                ov1Var.L5(true);
                return;
            case 13:
                ov1Var.L5(true);
                return;
            case 14:
                ov1Var.L5(false);
                kp8 kp8Var = new kp8((e) ov1Var, 24, true);
                kp8Var.n0 = false;
                kp8Var.G0 = new yl1(ov1Var, (byte) 8);
                kp8Var.show();
                return;
            case 15:
                ov1Var.x6(false, true, 0.0f);
                return;
            case 16:
                a8[] a8VarArr = ov1Var.m9;
                if (a8VarArr != null && a8VarArr.length > 0 && (a8Var = a8VarArr[0]) != null) {
                    a8Var.requestFocus();
                    ov1Var.m9[0].performAccessibilityAction(64, null);
                    ov1Var.m9[0].sendAccessibilityEvent(8);
                    return;
                }
                return;
            case 17:
                ov1Var.M7();
                ov1Var.O7();
                ov1Var.C5();
                ov1Var.E5();
                return;
            case 18:
                ov1Var.D0.N.clear();
                xt1 xt1Var = ov1Var.D0;
                xt1Var.M = false;
                xt1Var.J(true);
                ov1Var.qc(false);
                return;
            case 19:
                ov1Var.x6(false, true, 0.0f);
                return;
            case 20:
                ov1Var.x6(false, true, 0.0f);
                return;
            case 21:
                ov1Var.L5(true);
                et2.u(null, 2131743617, p31.b0(ov1Var), 2131623982, 36);
                return;
            case 22:
                ov1Var.D0.N.clear();
                xt1 xt1Var2 = ov1Var.D0;
                xt1Var2.M = false;
                xt1Var2.J(true);
                ov1Var.qc(false);
                return;
            case 23:
                ov1Var.hd = 0;
                ov1Var.id = false;
                ov1Var.A0.l1();
                return;
            case 24:
                ov1Var.Xa = false;
                ov1Var.ad();
                return;
            case 25:
                ds1 ds1Var = ov1Var.g3;
                if ((ds1Var == null || ds1Var.getVisibility() != 0) && (kj5Var = ov1Var.L1) != null) {
                    kj5Var.w();
                    return;
                }
                return;
            case 26:
                ov1Var.v5();
                return;
            case 27:
                if (ov1Var.h6 == 0 || SystemClock.elapsedRealtime() < ov1Var.h6 + 150) {
                    z = false;
                }
                ov1Var.ed(0, z);
                return;
            case 28:
                ov1Var.d6 = null;
                if (ov1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ov1Var.Da, ov1Var.getParentActivity());
                    boolean T = ae2.T(ov1Var.e);
                    hd hdVar2 = alertDialog$Builder.a;
                    if (T && !ov1Var.e.megagroup) {
                        hdVar2.U = ue6.M0(2131748831, null);
                        hdVar2.S = ue6.M0(2131748830, null);
                    } else {
                        hdVar2.U = ue6.M0(2131748829, null);
                        hdVar2.S = ue6.M0(2131748828, null);
                    }
                    alertDialog$Builder.j(ue6.M0(2131748827, null), new ip1(ov1Var, (byte) 3));
                    alertDialog$Builder.g(ue6.M0(2131752562, null), new ip1(ov1Var, (byte) 4));
                    ov1Var.showDialog(hdVar2);
                    return;
                }
                return;
            default:
                ov1Var.j5();
                return;
        }
    }
}

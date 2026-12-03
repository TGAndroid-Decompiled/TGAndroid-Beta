package defpackage;

import android.os.SystemClock;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ho1 implements Runnable {
    public final byte a;
    public final bw1 b;

    public ho1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override
    public final void run() {
        a8 a8Var;
        ek5 ek5Var;
        byte b = this.a;
        boolean z = true;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.Pc(false);
                return;
            case 1:
                bw1Var.Z4();
                return;
            case 2:
                bw1Var.a = (bw1Var.a + 1) % 3;
                return;
            case 3:
                bw1Var.b = !bw1Var.b;
                return;
            case 4:
                bw1Var.Y5 = null;
                bw1Var.D6();
                return;
            case 5:
                bw1Var.Y5 = null;
                bw1Var.D6();
                return;
            case 6:
                bw1Var.getClass();
                pd pdVar = new pd(3, bw1Var.Da, bw1Var.getParentActivity());
                bw1Var.ic = pdVar;
                pdVar.setOnShowListener(new sm1(bw1Var, (byte) 1));
                bw1Var.ic.setOnCancelListener(bw1Var.La);
                bw1Var.ic.q(500L);
                return;
            case 7:
                bw1Var.finishFragment();
                return;
            case 8:
                bw1Var.Hc(true);
                bw1Var.yd(true);
                b41.z(bw1Var, 4, 0, bw1Var.Da).j();
                return;
            case 9:
                bw1Var.ac = null;
                return;
            case 10:
                ns1 ns1Var = bw1Var.a0;
                if (ns1Var != null && bw1Var.Cd != null) {
                    boolean U0 = ns1Var.U0();
                    ns1 ns1Var2 = bw1Var.a0;
                    if (U0) {
                        ns1Var2.N0(false);
                        ol.F3(bw1Var.Cd.a);
                        ((cn0) bw1Var.Cd.b.b).a(false, true);
                        return;
                    }
                    ns1Var2.G1(false, false, false);
                    bw1Var.a0.h2();
                    ((cn0) bw1Var.Cd.b.b).a(true, true);
                    return;
                }
                return;
            case 11:
                bw1Var.Ja();
                return;
            case 12:
                bw1Var.M5(true);
                return;
            case 13:
                bw1Var.M5(true);
                return;
            case 14:
                bw1Var.M5(false);
                cq8 cq8Var = new cq8((e) bw1Var, 24, true);
                cq8Var.n0 = false;
                cq8Var.G0 = new lm1(bw1Var, (byte) 8);
                cq8Var.show();
                return;
            case 15:
                bw1Var.y6(false, true, 0.0f);
                return;
            case 16:
                a8[] a8VarArr = bw1Var.m9;
                if (a8VarArr != null && a8VarArr.length > 0 && (a8Var = a8VarArr[0]) != null) {
                    a8Var.requestFocus();
                    bw1Var.m9[0].performAccessibilityAction(64, null);
                    bw1Var.m9[0].sendAccessibilityEvent(8);
                    return;
                }
                return;
            case 17:
                bw1Var.N7();
                bw1Var.P7();
                bw1Var.D5();
                bw1Var.F5();
                return;
            case 18:
                bw1Var.D0.N.clear();
                ku1 ku1Var = bw1Var.D0;
                ku1Var.M = false;
                ku1Var.J(true);
                bw1Var.sc(false);
                return;
            case 19:
                bw1Var.y6(false, true, 0.0f);
                return;
            case 20:
                bw1Var.y6(false, true, 0.0f);
                return;
            case 21:
                bw1Var.M5(true);
                wt2.v(null, 2131743611, b41.b0(bw1Var), 2131623982, 36);
                return;
            case 22:
                bw1Var.D0.N.clear();
                ku1 ku1Var2 = bw1Var.D0;
                ku1Var2.M = false;
                ku1Var2.J(true);
                bw1Var.sc(false);
                return;
            case 23:
                bw1Var.hd = 0;
                bw1Var.id = false;
                bw1Var.A0.m1();
                return;
            case 24:
                bw1Var.Xa = false;
                bw1Var.cd();
                return;
            case 25:
                qs1 qs1Var = bw1Var.g3;
                if ((qs1Var == null || qs1Var.getVisibility() != 0) && (ek5Var = bw1Var.L1) != null) {
                    ek5Var.w();
                    return;
                }
                return;
            case 26:
                bw1Var.w5();
                return;
            case 27:
                if (bw1Var.h6 == 0 || SystemClock.elapsedRealtime() < bw1Var.h6 + 150) {
                    z = false;
                }
                bw1Var.gd(0, z);
                return;
            case 28:
                bw1Var.d6 = null;
                if (bw1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var.Da, bw1Var.getParentActivity());
                    boolean T = ne2.T(bw1Var.e);
                    pd pdVar2 = alertDialog$Builder.a;
                    if (T && !bw1Var.e.megagroup) {
                        pdVar2.U = of6.M0(2131748831, null);
                        pdVar2.S = of6.M0(2131748830, null);
                    } else {
                        pdVar2.U = of6.M0(2131748829, null);
                        pdVar2.S = of6.M0(2131748828, null);
                    }
                    alertDialog$Builder.j(of6.M0(2131748827, null), new vp1(bw1Var, (byte) 3));
                    alertDialog$Builder.g(of6.M0(2131752562, null), new vp1(bw1Var, (byte) 4));
                    bw1Var.showDialog(pdVar2);
                    return;
                }
                return;
            default:
                bw1Var.k5();
                return;
        }
    }
}

package defpackage;

import android.os.SystemClock;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class in1 implements Runnable {
    public final byte a;
    public final cv1 b;

    public in1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override
    public final void run() {
        a8 a8Var;
        ni5 ni5Var;
        byte b = this.a;
        boolean z = true;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.Oc(false);
                return;
            case 1:
                cv1Var.Y4();
                return;
            case 2:
                cv1Var.a = (cv1Var.a + 1) % 3;
                return;
            case 3:
                cv1Var.b = !cv1Var.b;
                return;
            case 4:
                cv1Var.Y5 = null;
                cv1Var.C6();
                return;
            case 5:
                cv1Var.Y5 = null;
                cv1Var.C6();
                return;
            case 6:
                cv1Var.getClass();
                id idVar = new id(3, cv1Var.Da, cv1Var.getParentActivity());
                cv1Var.ic = idVar;
                idVar.setOnShowListener(new tl1(cv1Var, (byte) 1));
                cv1Var.ic.setOnCancelListener(cv1Var.La);
                cv1Var.ic.q(500L);
                return;
            case 7:
                cv1Var.finishFragment();
                return;
            case 8:
                cv1Var.Gc(true);
                cv1Var.xd(true);
                e31.z(cv1Var, 4, 0, cv1Var.Da).j();
                return;
            case 9:
                cv1Var.ac = null;
                return;
            case 10:
                pr1 pr1Var = cv1Var.a0;
                if (pr1Var != null && cv1Var.Cd != null) {
                    boolean U0 = pr1Var.U0();
                    pr1 pr1Var2 = cv1Var.a0;
                    if (U0) {
                        pr1Var2.N0(false);
                        hl.F3(cv1Var.Cd.a);
                        ((fm0) cv1Var.Cd.b.b).a(false, true);
                        return;
                    }
                    pr1Var2.G1(false, false, false);
                    cv1Var.a0.h2();
                    ((fm0) cv1Var.Cd.b.b).a(true, true);
                    return;
                }
                return;
            case 11:
                cv1Var.Ia();
                return;
            case 12:
                cv1Var.L5(true);
                return;
            case 13:
                cv1Var.L5(true);
                return;
            case 14:
                cv1Var.L5(false);
                io8 io8Var = new io8((e) cv1Var, 24, true);
                io8Var.p0 = false;
                io8Var.I0 = new ml1(cv1Var, (byte) 8);
                io8Var.show();
                return;
            case 15:
                cv1Var.x6(false, true, 0.0f);
                return;
            case 16:
                a8[] a8VarArr = cv1Var.m9;
                if (a8VarArr != null && a8VarArr.length > 0 && (a8Var = a8VarArr[0]) != null) {
                    a8Var.requestFocus();
                    cv1Var.m9[0].performAccessibilityAction(64, null);
                    cv1Var.m9[0].sendAccessibilityEvent(8);
                    return;
                }
                return;
            case 17:
                cv1Var.M7();
                cv1Var.O7();
                cv1Var.C5();
                cv1Var.E5();
                return;
            case 18:
                cv1Var.D0.N.clear();
                lt1 lt1Var = cv1Var.D0;
                lt1Var.M = false;
                lt1Var.J(true);
                cv1Var.rc(false);
                return;
            case 19:
                cv1Var.x6(false, true, 0.0f);
                return;
            case 20:
                cv1Var.x6(false, true, 0.0f);
                return;
            case 21:
                cv1Var.L5(true);
                ls2.u(null, 2131743617, e31.b0(cv1Var), 2131623982, 36);
                return;
            case 22:
                cv1Var.D0.N.clear();
                lt1 lt1Var2 = cv1Var.D0;
                lt1Var2.M = false;
                lt1Var2.J(true);
                cv1Var.rc(false);
                return;
            case 23:
                cv1Var.hd = 0;
                cv1Var.id = false;
                cv1Var.A0.k1();
                return;
            case 24:
                cv1Var.Xa = false;
                cv1Var.bd();
                return;
            case 25:
                sr1 sr1Var = cv1Var.g3;
                if ((sr1Var == null || sr1Var.getVisibility() != 0) && (ni5Var = cv1Var.L1) != null) {
                    ni5Var.w();
                    return;
                }
                return;
            case 26:
                cv1Var.v5();
                return;
            case 27:
                if (cv1Var.h6 == 0 || SystemClock.elapsedRealtime() < cv1Var.h6 + 150) {
                    z = false;
                }
                cv1Var.fd(0, z);
                return;
            case 28:
                cv1Var.d6 = null;
                if (cv1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cv1Var.Da, cv1Var.getParentActivity());
                    boolean T = gd2.T(cv1Var.e);
                    id idVar2 = alertDialog$Builder.a;
                    if (T && !cv1Var.e.megagroup) {
                        idVar2.U = xd6.M0(2131748831, null);
                        idVar2.S = xd6.M0(2131748830, null);
                    } else {
                        idVar2.U = xd6.M0(2131748829, null);
                        idVar2.S = xd6.M0(2131748828, null);
                    }
                    alertDialog$Builder.j(xd6.M0(2131748827, null), new wo1(cv1Var, (byte) 3));
                    alertDialog$Builder.g(xd6.M0(2131752562, null), new wo1(cv1Var, (byte) 4));
                    cv1Var.showDialog(idVar2);
                    return;
                }
                return;
            default:
                cv1Var.j5();
                return;
        }
    }
}

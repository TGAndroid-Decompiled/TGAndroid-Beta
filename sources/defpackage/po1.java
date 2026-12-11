package defpackage;

import android.os.SystemClock;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class po1 implements Runnable {
    public final byte a;
    public final hw1 b;

    public po1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override
    public final void run() {
        c8 c8Var;
        xl5 xl5Var;
        byte b = this.a;
        boolean z = true;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                hw1Var.getClass();
                ce ceVar = new ce(3, hw1Var.Ha, hw1Var.getParentActivity());
                hw1Var.rc = ceVar;
                ceVar.setOnShowListener(new bn1(hw1Var, (byte) 1));
                hw1Var.rc.setOnCancelListener(hw1Var.Pa);
                hw1Var.rc.r(500L);
                return;
            case 1:
                hw1Var.A9();
                return;
            case 2:
                hw1Var.y1.d(true);
                return;
            case 3:
                hw1Var.a5();
                return;
            case 4:
                hw1Var.Y5 = null;
                hw1Var.E6();
                return;
            case 5:
                hw1Var.Y5 = null;
                hw1Var.E6();
                return;
            case 6:
                hw1Var.Rc(false);
                return;
            case 7:
                hw1Var.a = (hw1Var.a + 1) % 3;
                return;
            case 8:
                hw1Var.b = !hw1Var.b;
                return;
            case 9:
                hw1Var.Jc(true);
                hw1Var.Bd(true);
                m41.z(hw1Var, 4, 0, hw1Var.Ha).j();
                return;
            case 10:
                hw1Var.jc = null;
                return;
            case 11:
                ws1 ws1Var = hw1Var.a0;
                if (ws1Var != null && hw1Var.Od != null) {
                    boolean T0 = ws1Var.T0();
                    ws1 ws1Var2 = hw1Var.a0;
                    if (T0) {
                        ws1Var2.M0(false);
                        am.H3(hw1Var.Od.a);
                        ((on0) hw1Var.Od.b.b).a(false, true);
                        return;
                    }
                    ws1Var2.F1(false, false, false);
                    hw1Var.a0.g2();
                    ((on0) hw1Var.Od.b.b).a(true, true);
                    return;
                }
                return;
            case 12:
                hw1Var.Ka();
                return;
            case 13:
                hw1Var.N5(true);
                return;
            case 14:
                hw1Var.N5(true);
                return;
            case 15:
                hw1Var.N5(false);
                os8 os8Var = new os8((e) hw1Var, 24, true);
                os8Var.n0 = false;
                os8Var.G0 = new sm1(hw1Var, (byte) 8);
                os8Var.show();
                return;
            case 16:
                hw1Var.z6(false, true, 0.0f);
                return;
            case 17:
                hw1Var.z6(false, true, 0.0f);
                return;
            case 18:
                hw1Var.D0.N.clear();
                qu1 qu1Var = hw1Var.D0;
                qu1Var.M = false;
                qu1Var.J(true);
                hw1Var.uc(false);
                return;
            case 19:
                hw1Var.z6(false, true, 0.0f);
                return;
            case 20:
                hw1Var.O7();
                hw1Var.Q7();
                hw1Var.E5();
                hw1Var.G5();
                return;
            case 21:
                hw1Var.bb = false;
                hw1Var.fd();
                return;
            case 22:
                c8[] c8VarArr = hw1Var.m9;
                if (c8VarArr != null && c8VarArr.length > 0 && (c8Var = c8VarArr[0]) != null) {
                    c8Var.requestFocus();
                    hw1Var.m9[0].performAccessibilityAction(64, null);
                    hw1Var.m9[0].sendAccessibilityEvent(8);
                    return;
                }
                return;
            case 23:
                hw1Var.N5(true);
                ku2.u(null, 2131743544, m41.b0(hw1Var), 2131623982, 36);
                return;
            case 24:
                hw1Var.D0.N.clear();
                qu1 qu1Var2 = hw1Var.D0;
                qu1Var2.M = false;
                qu1Var2.J(true);
                hw1Var.uc(false);
                return;
            case 25:
                hw1Var.qd = 0;
                hw1Var.rd = false;
                hw1Var.A0.m1();
                return;
            case 26:
                zs1 zs1Var = hw1Var.g3;
                if ((zs1Var == null || zs1Var.getVisibility() != 0) && (xl5Var = hw1Var.L1) != null) {
                    xl5Var.w();
                    return;
                }
                return;
            case 27:
                hw1Var.x5();
                return;
            case 28:
                if (hw1Var.h6 == 0 || SystemClock.elapsedRealtime() < hw1Var.h6 + 150) {
                    z = false;
                }
                hw1Var.jd(0, z);
                return;
            default:
                hw1Var.d6 = null;
                if (hw1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hw1Var.Ha, hw1Var.getParentActivity());
                    boolean T = ve2.T(hw1Var.e);
                    ce ceVar2 = alertDialog$Builder.a;
                    if (T && !hw1Var.e.megagroup) {
                        ceVar2.U = jh6.M0(2131748815, null);
                        ceVar2.S = jh6.M0(2131748814, null);
                    } else {
                        ceVar2.U = jh6.M0(2131748813, null);
                        ceVar2.S = jh6.M0(2131748812, null);
                    }
                    alertDialog$Builder.j(jh6.M0(2131748811, null), new pm1(hw1Var, (byte) 5));
                    alertDialog$Builder.g(jh6.M0(2131752564, null), new pm1(hw1Var, (byte) 6));
                    hw1Var.showDialog(ceVar2);
                    return;
                }
                return;
        }
    }
}

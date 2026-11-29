package defpackage;

import android.os.SystemClock;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class go1 implements Runnable {
    public final byte a;
    public final zv1 b;

    public go1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void run() {
        a8 a8Var;
        ei5 ei5Var;
        byte b = this.a;
        boolean z = true;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.Qc(false);
                return;
            case 1:
                zv1Var.Z4();
                return;
            case 2:
                zv1Var.a = (zv1Var.a + 1) % 3;
                return;
            case 3:
                zv1Var.b = !zv1Var.b;
                return;
            case 4:
                zv1Var.Y5 = null;
                zv1Var.D6();
                return;
            case 5:
                zv1Var.Y5 = null;
                zv1Var.D6();
                return;
            case 6:
                zv1Var.getClass();
                ie ieVar = new ie(3, zv1Var.Ca, zv1Var.getParentActivity());
                zv1Var.hc = ieVar;
                ieVar.setOnShowListener(new rm1(zv1Var, (byte) 1));
                zv1Var.hc.setOnCancelListener(zv1Var.Ka);
                zv1Var.hc.q(500L);
                return;
            case 7:
                zv1Var.finishFragment();
                return;
            case 8:
                zv1Var.Ic(true);
                zv1Var.zd(true);
                d41.z(zv1Var, 4, 0, zv1Var.Ca).j();
                return;
            case 9:
                zv1Var.Xb = null;
                return;
            case 10:
                ns1 ns1Var = zv1Var.a0;
                if (ns1Var != null && zv1Var.Bd != null) {
                    boolean V0 = ns1Var.V0();
                    ns1 ns1Var2 = zv1Var.a0;
                    if (V0) {
                        ns1Var2.N0(false);
                        hm.E3(zv1Var.Bd.a);
                        ((fn0) zv1Var.Bd.b.b).a(false, true);
                        return;
                    }
                    ns1Var2.I1(false, false, false);
                    zv1Var.a0.j2();
                    ((fn0) zv1Var.Bd.b.b).a(true, true);
                    return;
                }
                return;
            case 11:
                zv1Var.Ka();
                return;
            case 12:
                zv1Var.M5(true);
                return;
            case 13:
                zv1Var.M5(true);
                return;
            case 14:
                zv1Var.M5(false);
                jn8 jn8Var = new jn8((e) zv1Var, 24, true);
                jn8Var.p0 = false;
                jn8Var.I0 = new km1(zv1Var, (byte) 8);
                jn8Var.show();
                return;
            case 15:
                zv1Var.y6(false, true, 0.0f);
                return;
            case 16:
                a8[] a8VarArr = zv1Var.l9;
                if (a8VarArr != null && a8VarArr.length > 0 && (a8Var = a8VarArr[0]) != null) {
                    a8Var.requestFocus();
                    zv1Var.l9[0].performAccessibilityAction(64, null);
                    zv1Var.l9[0].sendAccessibilityEvent(8);
                    return;
                }
                return;
            case 17:
                zv1Var.O7();
                zv1Var.Q7();
                zv1Var.D5();
                zv1Var.F5();
                return;
            case 18:
                zv1Var.D0.N.clear();
                iu1 iu1Var = zv1Var.D0;
                iu1Var.M = false;
                iu1Var.J(true);
                zv1Var.tc(false);
                return;
            case 19:
                zv1Var.y6(false, true, 0.0f);
                return;
            case 20:
                zv1Var.y6(false, true, 0.0f);
                return;
            case 21:
                zv1Var.M5(true);
                ht2.v(null, 2131743593, d41.b0(zv1Var), 2131623982, 36);
                return;
            case 22:
                zv1Var.D0.N.clear();
                iu1 iu1Var2 = zv1Var.D0;
                iu1Var2.M = false;
                iu1Var2.J(true);
                zv1Var.tc(false);
                return;
            case 23:
                zv1Var.gd = 0;
                zv1Var.hd = false;
                zv1Var.A0.j1();
                return;
            case 24:
                zv1Var.Wa = false;
                zv1Var.dd();
                return;
            case 25:
                qs1 qs1Var = zv1Var.g3;
                if ((qs1Var == null || qs1Var.getVisibility() != 0) && (ei5Var = zv1Var.L1) != null) {
                    ei5Var.w();
                    return;
                }
                return;
            case 26:
                zv1Var.w5();
                return;
            case 27:
                if (zv1Var.h6 == 0 || SystemClock.elapsedRealtime() < zv1Var.h6 + 150) {
                    z = false;
                }
                zv1Var.hd(0, z);
                return;
            case 28:
                zv1Var.d6 = null;
                if (zv1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var.Ca, zv1Var.getParentActivity());
                    boolean T = de2.T(zv1Var.e);
                    ie ieVar2 = alertDialog$Builder.a;
                    if (T && !zv1Var.e.megagroup) {
                        ieVar2.U = nd6.M0(2131748807, null);
                        ieVar2.S = nd6.M0(2131748806, null);
                    } else {
                        ieVar2.U = nd6.M0(2131748805, null);
                        ieVar2.S = nd6.M0(2131748804, null);
                    }
                    alertDialog$Builder.j(nd6.M0(2131748803, null), new up1(zv1Var, (byte) 3));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), new up1(zv1Var, (byte) 4));
                    zv1Var.showDialog(ieVar2);
                    return;
                }
                return;
            default:
                zv1Var.k5();
                return;
        }
    }
}

package defpackage;

import android.os.SystemClock;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class jp1 implements Runnable {
    public final byte a;
    public final zw1 b;

    public jp1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override
    public final void run() {
        c8 c8Var;
        pr5 pr5Var;
        byte b = this.a;
        boolean z = true;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                zw1Var.getClass();
                ee eeVar = new ee(3, zw1Var.Ka, zw1Var.getParentActivity());
                zw1Var.uc = eeVar;
                eeVar.setOnShowListener(new vn1(zw1Var, (byte) 1));
                zw1Var.uc.setOnCancelListener(zw1Var.Sa);
                zw1Var.uc.r(500L);
                return;
            case 1:
                zw1Var.D9();
                return;
            case 2:
                zw1Var.B1.d(true);
                return;
            case 3:
                zw1Var.Vc(false);
                return;
            case 4:
                zw1Var.f5();
                return;
            case 5:
                zw1Var.b6 = null;
                zw1Var.J6();
                return;
            case 6:
                zw1Var.b6 = null;
                zw1Var.J6();
                return;
            case 7:
                zw1Var.a = (zw1Var.a + 1) % 3;
                return;
            case 8:
                zw1Var.b = !zw1Var.b;
                return;
            case 9:
                zw1Var.Nc(true);
                zw1Var.Gd(true);
                d51.z(zw1Var, 4, 0, zw1Var.Ka).j();
                return;
            case 10:
                zw1Var.mc = null;
                return;
            case 11:
                ot1 ot1Var = zw1Var.d0;
                if (ot1Var != null && zw1Var.Rd != null) {
                    boolean W0 = ot1Var.W0();
                    ot1 ot1Var2 = zw1Var.d0;
                    if (W0) {
                        ot1Var2.P0(false);
                        cm.H3(zw1Var.Rd.a);
                        ((fo0) zw1Var.Rd.b.b).a(false, true);
                        return;
                    }
                    ot1Var2.I1(false, false, false);
                    zw1Var.d0.j2();
                    ((fo0) zw1Var.Rd.b.b).a(true, true);
                    return;
                }
                return;
            case 12:
                zw1Var.Na();
                return;
            case 13:
                zw1Var.S5(true);
                return;
            case 14:
                zw1Var.S5(true);
                return;
            case 15:
                zw1Var.S5(false);
                m09 m09Var = new m09((e) zw1Var, 24, true);
                m09Var.q0 = false;
                m09Var.J0 = new mn1(zw1Var, (byte) 8);
                m09Var.show();
                return;
            case 16:
                zw1Var.E6(false, true, 0.0f);
                return;
            case 17:
                zw1Var.E6(false, true, 0.0f);
                return;
            case 18:
                zw1Var.R7();
                zw1Var.T7();
                zw1Var.J5();
                zw1Var.L5();
                return;
            case 19:
                zw1Var.eb = false;
                zw1Var.kd();
                return;
            case 20:
                zw1Var.G0.Q.clear();
                iv1 iv1Var = zw1Var.G0;
                iv1Var.P = false;
                iv1Var.J(true);
                zw1Var.yc(false);
                return;
            case 21:
                zw1Var.E6(false, true, 0.0f);
                return;
            case 22:
                c8[] c8VarArr = zw1Var.q9;
                if (c8VarArr != null && c8VarArr.length > 0 && (c8Var = c8VarArr[0]) != null) {
                    c8Var.requestFocus();
                    zw1Var.q9[0].performAccessibilityAction(64, null);
                    zw1Var.q9[0].sendAccessibilityEvent(8);
                    return;
                }
                return;
            case 23:
                zw1Var.S5(true);
                xv2.v(null, 2131743492, d51.b0(zw1Var), 2131623982, 36);
                return;
            case 24:
                zw1Var.G0.Q.clear();
                iv1 iv1Var2 = zw1Var.G0;
                iv1Var2.P = false;
                iv1Var2.J(true);
                zw1Var.yc(false);
                return;
            case 25:
                zw1Var.td = 0;
                zw1Var.ud = false;
                zw1Var.D0.m1();
                return;
            case 26:
                rt1 rt1Var = zw1Var.j3;
                if ((rt1Var == null || rt1Var.getVisibility() != 0) && (pr5Var = zw1Var.O1) != null) {
                    pr5Var.x();
                    return;
                }
                return;
            case 27:
                zw1Var.C5();
                return;
            case 28:
                if (zw1Var.k6 == 0 || SystemClock.elapsedRealtime() < zw1Var.k6 + 150) {
                    z = false;
                }
                zw1Var.od(0, z);
                return;
            default:
                zw1Var.g6 = null;
                if (zw1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zw1Var.Ka, zw1Var.getParentActivity());
                    boolean T = dg2.T(zw1Var.e);
                    ee eeVar2 = alertDialog$Builder.a;
                    if (T && !zw1Var.e.megagroup) {
                        eeVar2.X = on6.M0(2131748770, null);
                        eeVar2.V = on6.M0(2131748769, null);
                    } else {
                        eeVar2.X = on6.M0(2131748768, null);
                        eeVar2.V = on6.M0(2131748767, null);
                    }
                    alertDialog$Builder.j(on6.M0(2131748766, null), new jn1(zw1Var, (byte) 5));
                    alertDialog$Builder.g(on6.M0(2131752564, null), new jn1(zw1Var, (byte) 6));
                    zw1Var.showDialog(eeVar2);
                    return;
                }
                return;
        }
    }
}

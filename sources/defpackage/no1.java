package defpackage;

import android.os.SystemClock;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class no1 implements Runnable {
    public final byte a;
    public final gw1 b;

    public no1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final void run() {
        c8 c8Var;
        uk5 uk5Var;
        byte b = this.a;
        boolean z = true;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.getClass();
                wd wdVar = new wd(3, gw1Var.Da, gw1Var.getParentActivity());
                gw1Var.nc = wdVar;
                wdVar.setOnShowListener(new zm1(gw1Var, (byte) 1));
                gw1Var.nc.setOnCancelListener(gw1Var.La);
                gw1Var.nc.t(500L);
                return;
            case 1:
                gw1Var.z9();
                return;
            case 2:
                gw1Var.y1.d(true);
                return;
            case 3:
                gw1Var.Z4();
                return;
            case 4:
                gw1Var.Y5 = null;
                gw1Var.D6();
                return;
            case 5:
                gw1Var.Y5 = null;
                gw1Var.D6();
                return;
            case 6:
                gw1Var.Qc(false);
                return;
            case 7:
                gw1Var.a = (gw1Var.a + 1) % 3;
                return;
            case 8:
                gw1Var.b = !gw1Var.b;
                return;
            case 9:
                gw1Var.Ic(true);
                gw1Var.Ad(true);
                h41.z(gw1Var, 4, 0, gw1Var.Da).j();
                return;
            case 10:
                gw1Var.fc = null;
                return;
            case 11:
                ts1 ts1Var = gw1Var.a0;
                if (ts1Var != null && gw1Var.Kd != null) {
                    boolean T0 = ts1Var.T0();
                    ts1 ts1Var2 = gw1Var.a0;
                    if (T0) {
                        ts1Var2.M0(false);
                        ul.G3(gw1Var.Kd.a);
                        ((in0) gw1Var.Kd.b.b).a(false, true);
                        return;
                    }
                    ts1Var2.F1(false, false, false);
                    gw1Var.a0.g2();
                    ((in0) gw1Var.Kd.b.b).a(true, true);
                    return;
                }
                return;
            case 12:
                gw1Var.Ja();
                return;
            case 13:
                gw1Var.M5(true);
                return;
            case 14:
                gw1Var.M5(true);
                return;
            case 15:
                gw1Var.M5(false);
                tr8 tr8Var = new tr8((e) gw1Var, 24, true);
                tr8Var.n0 = false;
                tr8Var.G0 = new qm1(gw1Var, (byte) 8);
                tr8Var.show();
                return;
            case 16:
                gw1Var.y6(false, true, 0.0f);
                return;
            case 17:
                gw1Var.y6(false, true, 0.0f);
                return;
            case 18:
                gw1Var.D0.N.clear();
                pu1 pu1Var = gw1Var.D0;
                pu1Var.M = false;
                pu1Var.J(true);
                gw1Var.tc(false);
                return;
            case 19:
                gw1Var.y6(false, true, 0.0f);
                return;
            case 20:
                gw1Var.N7();
                gw1Var.P7();
                gw1Var.D5();
                gw1Var.F5();
                return;
            case 21:
                gw1Var.Xa = false;
                gw1Var.ed();
                return;
            case 22:
                c8[] c8VarArr = gw1Var.m9;
                if (c8VarArr != null && c8VarArr.length > 0 && (c8Var = c8VarArr[0]) != null) {
                    c8Var.requestFocus();
                    gw1Var.m9[0].performAccessibilityAction(64, null);
                    gw1Var.m9[0].sendAccessibilityEvent(8);
                    return;
                }
                return;
            case 23:
                gw1Var.M5(true);
                gu2.u(null, 2131743567, h41.b0(gw1Var), 2131623982, 36);
                return;
            case 24:
                gw1Var.D0.N.clear();
                pu1 pu1Var2 = gw1Var.D0;
                pu1Var2.M = false;
                pu1Var2.J(true);
                gw1Var.tc(false);
                return;
            case 25:
                gw1Var.md = 0;
                gw1Var.nd = false;
                gw1Var.A0.m1();
                return;
            case 26:
                ws1 ws1Var = gw1Var.g3;
                if ((ws1Var == null || ws1Var.getVisibility() != 0) && (uk5Var = gw1Var.L1) != null) {
                    uk5Var.w();
                    return;
                }
                return;
            case 27:
                gw1Var.w5();
                return;
            case 28:
                if (gw1Var.h6 == 0 || SystemClock.elapsedRealtime() < gw1Var.h6 + 150) {
                    z = false;
                }
                gw1Var.id(0, z);
                return;
            default:
                gw1Var.d6 = null;
                if (gw1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var.Da, gw1Var.getParentActivity());
                    boolean T = se2.T(gw1Var.e);
                    wd wdVar2 = alertDialog$Builder.a;
                    if (T && !gw1Var.e.megagroup) {
                        wdVar2.U = fg6.M0(2131748832, null);
                        wdVar2.S = fg6.M0(2131748831, null);
                    } else {
                        wdVar2.U = fg6.M0(2131748830, null);
                        wdVar2.S = fg6.M0(2131748829, null);
                    }
                    alertDialog$Builder.j(fg6.M0(2131748828, null), new nm1(gw1Var, (byte) 5));
                    alertDialog$Builder.g(fg6.M0(2131752563, null), new nm1(gw1Var, (byte) 6));
                    gw1Var.showDialog(wdVar2);
                    return;
                }
                return;
        }
    }
}

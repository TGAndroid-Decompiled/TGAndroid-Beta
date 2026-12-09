package defpackage;

import android.os.SystemClock;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class so1 implements Runnable {
    public final byte a;
    public final kw1 b;

    public so1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override
    public final void run() {
        c8 c8Var;
        yl5 yl5Var;
        byte b = this.a;
        boolean z = true;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                kw1Var.getClass();
                de deVar = new de(3, kw1Var.Da, kw1Var.getParentActivity());
                kw1Var.nc = deVar;
                deVar.setOnShowListener(new en1(kw1Var, (byte) 1));
                kw1Var.nc.setOnCancelListener(kw1Var.La);
                kw1Var.nc.r(500L);
                return;
            case 1:
                kw1Var.z9();
                return;
            case 2:
                kw1Var.y1.d(true);
                return;
            case 3:
                kw1Var.Z4();
                return;
            case 4:
                kw1Var.Y5 = null;
                kw1Var.D6();
                return;
            case 5:
                kw1Var.Y5 = null;
                kw1Var.D6();
                return;
            case 6:
                kw1Var.Qc(false);
                return;
            case 7:
                kw1Var.a = (kw1Var.a + 1) % 3;
                return;
            case 8:
                kw1Var.b = !kw1Var.b;
                return;
            case 9:
                kw1Var.Ic(true);
                kw1Var.Ad(true);
                m41.z(kw1Var, 4, 0, kw1Var.Da).j();
                return;
            case 10:
                kw1Var.fc = null;
                return;
            case 11:
                ys1 ys1Var = kw1Var.a0;
                if (ys1Var != null && kw1Var.Kd != null) {
                    boolean T0 = ys1Var.T0();
                    ys1 ys1Var2 = kw1Var.a0;
                    if (T0) {
                        ys1Var2.M0(false);
                        bm.H3(kw1Var.Kd.a);
                        ((nn0) kw1Var.Kd.b.b).a(false, true);
                        return;
                    }
                    ys1Var2.F1(false, false, false);
                    kw1Var.a0.g2();
                    ((nn0) kw1Var.Kd.b.b).a(true, true);
                    return;
                }
                return;
            case 12:
                kw1Var.Ja();
                return;
            case 13:
                kw1Var.M5(true);
                return;
            case 14:
                kw1Var.M5(true);
                return;
            case 15:
                kw1Var.M5(false);
                ys8 ys8Var = new ys8((e) kw1Var, 24, true);
                ys8Var.n0 = false;
                ys8Var.G0 = new vm1(kw1Var, (byte) 8);
                ys8Var.show();
                return;
            case 16:
                kw1Var.y6(false, true, 0.0f);
                return;
            case 17:
                kw1Var.y6(false, true, 0.0f);
                return;
            case 18:
                kw1Var.D0.N.clear();
                tu1 tu1Var = kw1Var.D0;
                tu1Var.M = false;
                tu1Var.J(true);
                kw1Var.tc(false);
                return;
            case 19:
                kw1Var.y6(false, true, 0.0f);
                return;
            case 20:
                kw1Var.N7();
                kw1Var.P7();
                kw1Var.D5();
                kw1Var.F5();
                return;
            case 21:
                kw1Var.Xa = false;
                kw1Var.ed();
                return;
            case 22:
                c8[] c8VarArr = kw1Var.m9;
                if (c8VarArr != null && c8VarArr.length > 0 && (c8Var = c8VarArr[0]) != null) {
                    c8Var.requestFocus();
                    kw1Var.m9[0].performAccessibilityAction(64, null);
                    kw1Var.m9[0].sendAccessibilityEvent(8);
                    return;
                }
                return;
            case 23:
                kw1Var.M5(true);
                lu2.u(null, 2131743558, m41.b0(kw1Var), 2131623982, 36);
                return;
            case 24:
                kw1Var.D0.N.clear();
                tu1 tu1Var2 = kw1Var.D0;
                tu1Var2.M = false;
                tu1Var2.J(true);
                kw1Var.tc(false);
                return;
            case 25:
                kw1Var.md = 0;
                kw1Var.nd = false;
                kw1Var.A0.m1();
                return;
            case 26:
                bt1 bt1Var = kw1Var.g3;
                if ((bt1Var == null || bt1Var.getVisibility() != 0) && (yl5Var = kw1Var.L1) != null) {
                    yl5Var.w();
                    return;
                }
                return;
            case 27:
                kw1Var.w5();
                return;
            case 28:
                if (kw1Var.h6 == 0 || SystemClock.elapsedRealtime() < kw1Var.h6 + 150) {
                    z = false;
                }
                kw1Var.id(0, z);
                return;
            default:
                kw1Var.d6 = null;
                if (kw1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kw1Var.Da, kw1Var.getParentActivity());
                    boolean T = we2.T(kw1Var.e);
                    de deVar2 = alertDialog$Builder.a;
                    if (T && !kw1Var.e.megagroup) {
                        deVar2.U = kh6.M0(2131748823, null);
                        deVar2.S = kh6.M0(2131748822, null);
                    } else {
                        deVar2.U = kh6.M0(2131748821, null);
                        deVar2.S = kh6.M0(2131748820, null);
                    }
                    alertDialog$Builder.j(kh6.M0(2131748819, null), new sm1(kw1Var, (byte) 5));
                    alertDialog$Builder.g(kh6.M0(2131752563, null), new sm1(kw1Var, (byte) 6));
                    kw1Var.showDialog(deVar2);
                    return;
                }
                return;
        }
    }
}

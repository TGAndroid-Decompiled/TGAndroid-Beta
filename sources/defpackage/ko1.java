package defpackage;

import android.os.SystemClock;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class ko1 implements Runnable {
    public final byte a;
    public final zv1 b;

    public ko1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void run() {
        c8 c8Var;
        in5 in5Var;
        byte b = this.a;
        boolean z = true;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.Ua = null;
                zv1Var.Ta = -1;
                View view = zv1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    return;
                }
                return;
            case 1:
                zv1Var.getClass();
                de deVar = new de(3, zv1Var.Ia, zv1Var.getParentActivity());
                zv1Var.tc = deVar;
                deVar.setOnShowListener(new wm1(zv1Var, (byte) 1));
                zv1Var.tc.setOnCancelListener(zv1Var.Qa);
                zv1Var.tc.r(500L);
                return;
            case 2:
                zv1Var.y9();
                return;
            case 3:
                zv1Var.z1.d(true);
                return;
            case 4:
                zv1Var.Sc(false);
                return;
            case 5:
                zv1Var.Y4();
                return;
            case 6:
                zv1Var.Z5 = null;
                zv1Var.C6();
                return;
            case 7:
                zv1Var.Z5 = null;
                zv1Var.C6();
                return;
            case 8:
                zv1Var.a = (zv1Var.a + 1) % 3;
                return;
            case 9:
                zv1Var.b = !zv1Var.b;
                return;
            case 10:
                zv1Var.Kc(true);
                zv1Var.Dd(true);
                j41.z(zv1Var, 4, 0, zv1Var.Ia).j();
                return;
            case 11:
                zv1Var.lc = null;
                return;
            case 12:
                ps1 ps1Var = zv1Var.b0;
                if (ps1Var != null && zv1Var.Qd != null) {
                    boolean U0 = ps1Var.U0();
                    ps1 ps1Var2 = zv1Var.b0;
                    if (U0) {
                        ps1Var2.N0(false);
                        bm.I3(zv1Var.Qd.a);
                        ((mn0) zv1Var.Qd.b.b).a(false, true);
                        return;
                    }
                    ps1Var2.G1(false, false, false);
                    zv1Var.b0.h2();
                    ((mn0) zv1Var.Qd.b.b).a(true, true);
                    return;
                }
                return;
            case 13:
                zv1Var.Ia();
                return;
            case 14:
                zv1Var.L5(true);
                return;
            case 15:
                zv1Var.L5(true);
                return;
            case 16:
                zv1Var.L5(false);
                lv8 lv8Var = new lv8((e) zv1Var, 24, true);
                lv8Var.n0 = false;
                lv8Var.G0 = new nm1(zv1Var, (byte) 8);
                lv8Var.show();
                return;
            case 17:
                zv1Var.x6(false, true, 0.0f);
                return;
            case 18:
                zv1Var.x6(false, true, 0.0f);
                return;
            case 19:
                zv1Var.L7();
                zv1Var.N7();
                zv1Var.C5();
                zv1Var.E5();
                return;
            case 20:
                zv1Var.cb = false;
                zv1Var.hd();
                return;
            case 21:
                zv1Var.E0.N.clear();
                iu1 iu1Var = zv1Var.E0;
                iu1Var.M = false;
                iu1Var.J(true);
                zv1Var.uc(false);
                return;
            case 22:
                zv1Var.x6(false, true, 0.0f);
                return;
            case 23:
                c8[] c8VarArr = zv1Var.o9;
                if (c8VarArr != null && c8VarArr.length > 0 && (c8Var = c8VarArr[0]) != null) {
                    c8Var.requestFocus();
                    zv1Var.o9[0].performAccessibilityAction(64, null);
                    zv1Var.o9[0].sendAccessibilityEvent(8);
                    return;
                }
                return;
            case 24:
                zv1Var.L5(true);
                xu2.u(null, 2131743447, j41.b0(zv1Var), 2131623982, 36);
                return;
            case 25:
                zv1Var.E0.N.clear();
                iu1 iu1Var2 = zv1Var.E0;
                iu1Var2.M = false;
                iu1Var2.J(true);
                zv1Var.uc(false);
                return;
            case 26:
                zv1Var.sd = 0;
                zv1Var.td = false;
                zv1Var.B0.n1();
                return;
            case 27:
                ss1 ss1Var = zv1Var.h3;
                if ((ss1Var == null || ss1Var.getVisibility() != 0) && (in5Var = zv1Var.M1) != null) {
                    in5Var.x();
                    return;
                }
                return;
            case 28:
                zv1Var.v5();
                return;
            default:
                if (zv1Var.i6 == 0 || SystemClock.elapsedRealtime() < zv1Var.i6 + 150) {
                    z = false;
                }
                zv1Var.ld(0, z);
                return;
        }
    }
}

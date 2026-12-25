package defpackage;

import android.os.SystemClock;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class fq1 implements Runnable {
    public final byte a;
    public final wx1 b;

    public fq1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override
    public final void run() {
        c8 c8Var;
        ss5 ss5Var;
        byte b = this.a;
        boolean z = true;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.Ya = null;
                wx1Var.Xa = -1;
                View view = wx1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    return;
                }
                return;
            case 1:
                wx1Var.getClass();
                ef efVar = new ef(3, wx1Var.Ma, wx1Var.getParentActivity());
                wx1Var.yc = efVar;
                efVar.setOnShowListener(new ro1(wx1Var, (byte) 1));
                wx1Var.yc.setOnCancelListener(wx1Var.Ua);
                wx1Var.yc.r(500L);
                return;
            case 2:
                wx1Var.H9();
                return;
            case 3:
                wx1Var.C1.d(true);
                return;
            case 4:
                wx1Var.cd(false);
                return;
            case 5:
                wx1Var.f5();
                return;
            case 6:
                wx1Var.c6 = null;
                wx1Var.K6();
                return;
            case 7:
                wx1Var.c6 = null;
                wx1Var.K6();
                return;
            case 8:
                wx1Var.a = (wx1Var.a + 1) % 3;
                return;
            case 9:
                wx1Var.b = !wx1Var.b;
                return;
            case 10:
                wx1Var.Uc(true);
                wx1Var.Nd(true);
                b61.z(wx1Var, 4, 0, wx1Var.Ma).j();
                return;
            case 11:
                wx1Var.oc = null;
                return;
            case 12:
                ju1 ju1Var = wx1Var.e0;
                if (ju1Var != null && wx1Var.Vd != null) {
                    boolean Z0 = ju1Var.Z0();
                    ju1 ju1Var2 = wx1Var.e0;
                    if (Z0) {
                        ju1Var2.Q0(false);
                        cn.I3(wx1Var.Vd.a);
                        ((ep0) wx1Var.Vd.b.c).a(false, true);
                        return;
                    }
                    ju1Var2.M1(false, false, false);
                    wx1Var.e0.n2();
                    ((ep0) wx1Var.Vd.b.c).a(true, true);
                    return;
                }
                return;
            case 13:
                wx1Var.Ra();
                return;
            case 14:
                wx1Var.S5(true);
                return;
            case 15:
                wx1Var.S5(true);
                return;
            case 16:
                wx1Var.S5(false);
                a19 a19Var = new a19((e) wx1Var, 24, true);
                a19Var.q0 = false;
                a19Var.J0 = new io1(wx1Var, (byte) 8);
                a19Var.show();
                return;
            case 17:
                wx1Var.E6(false, true, 0.0f);
                return;
            case 18:
                wx1Var.E6(false, true, 0.0f);
                return;
            case 19:
                wx1Var.T7();
                wx1Var.V7();
                wx1Var.J5();
                wx1Var.L5();
                return;
            case 20:
                wx1Var.gb = false;
                wx1Var.rd();
                return;
            case 21:
                wx1Var.H0.Q.clear();
                ew1 ew1Var = wx1Var.H0;
                ew1Var.P = false;
                ew1Var.J(true);
                wx1Var.Ec(false);
                return;
            case 22:
                wx1Var.E6(false, true, 0.0f);
                return;
            case 23:
                c8[] c8VarArr = wx1Var.s9;
                if (c8VarArr != null && c8VarArr.length > 0 && (c8Var = c8VarArr[0]) != null) {
                    c8Var.requestFocus();
                    wx1Var.s9[0].performAccessibilityAction(64, null);
                    wx1Var.s9[0].sendAccessibilityEvent(8);
                    return;
                }
                return;
            case 24:
                wx1Var.S5(true);
                yw2.v(null, 2131743419, b61.b0(wx1Var), 2131623982, 36);
                return;
            case 25:
                wx1Var.H0.Q.clear();
                ew1 ew1Var2 = wx1Var.H0;
                ew1Var2.P = false;
                ew1Var2.J(true);
                wx1Var.Ec(false);
                return;
            case 26:
                wx1Var.xd = 0;
                wx1Var.yd = false;
                wx1Var.E0.n1();
                return;
            case 27:
                mu1 mu1Var = wx1Var.k3;
                if ((mu1Var == null || mu1Var.getVisibility() != 0) && (ss5Var = wx1Var.P1) != null) {
                    ss5Var.y();
                    return;
                }
                return;
            case 28:
                wx1Var.C5();
                return;
            default:
                if (wx1Var.l6 == 0 || SystemClock.elapsedRealtime() < wx1Var.l6 + 150) {
                    z = false;
                }
                wx1Var.vd(0, z);
                return;
        }
    }
}

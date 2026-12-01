package defpackage;

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;
public final class d98 implements Runnable {
    public final byte a;
    public final xa8 b;

    public d98(xa8 xa8Var, byte b) {
        this.a = b;
        this.b = xa8Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        boolean z = false;
        xa8 xa8Var = this.b;
        switch (b) {
            case 0:
                xa8Var.h0(true);
                return;
            case 1:
                xa8Var.X0(false);
                fg7.e1().edit().putInt("taptostorysoundhint", fg7.e1().getInt("taptostorysoundhint", 0) + 1).apply();
                return;
            case 2:
                xa8Var.Z1.setVisibility(8);
                return;
            case 3:
                if (!xa8Var.z0.H0) {
                    xa8Var.p3 = null;
                    if (xa8Var.x0 == null) {
                        lj5 lj5Var = new lj5(xa8Var.getContext(), 3);
                        lj5Var.o(1.0f, -22.0f);
                        xa8Var.x0 = lj5Var;
                        lj5Var.i(yn2.o(yn2.f(0.13f, -16777216, -1), 240));
                        lj5 lj5Var2 = xa8Var.x0;
                        lj5Var2.V = false;
                        lj5Var2.u(ve6.M0(2131746118, null));
                        xa8Var.x0.setPadding(gl.M(8.0f), 0, gl.M(8.0f), gl.M(1.0f));
                        ca8 ca8Var = xa8Var.S0;
                        lj5 lj5Var3 = xa8Var.x0;
                        if (xa8Var.n2) {
                            f = 0.0f;
                        } else {
                            f = 56.0f;
                        }
                        ca8Var.addView(lj5Var3, uxe.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, f));
                    }
                    xa8Var.x0.w();
                    vja.G(true);
                    return;
                }
                return;
            case 4:
                xa8Var.K0();
                return;
            case 5:
                ((ehb) xa8Var.G1).b(true);
                return;
            case 6:
                xa8Var.H0();
                return;
            case 7:
                xa8Var.A3 = 0L;
                p98 p98Var = xa8Var.R1;
                if (p98Var != null) {
                    p98Var.Q(true);
                    xa8Var.R1.J2();
                    xa8Var.h0(true);
                    return;
                }
                return;
            case 8:
                Activity X = gl.X(xa8Var.getContext());
                if (X != null) {
                    l68 l68Var = new l68(xa8Var, X, (byte) 4);
                    nhb nhbVar = ((ehb) xa8Var.G1).d;
                    mhb mhbVar = nhbVar.A0;
                    if (mhbVar != null) {
                        z = mhbVar.release(l68Var);
                        nhbVar.A0 = null;
                    }
                    if (!z) {
                        gl.e3(l68Var, 80L);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                nhb nhbVar2 = ((ehb) xa8Var.G1).d;
                nhbVar2.i1 = false;
                nhbVar2.U();
                return;
            case 10:
                xa8Var.E0(null);
                return;
            case 11:
                nhb nhbVar3 = xa8Var.z0;
                if (nhbVar3 != null) {
                    nhbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            default:
                xa8Var.J3 = true;
                xa8Var.setActive(false);
                return;
        }
    }
}

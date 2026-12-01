package defpackage;

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;
public final class a98 implements Runnable {
    public final byte a;
    public final ua8 b;

    public a98(ua8 ua8Var, byte b) {
        this.a = b;
        this.b = ua8Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        boolean z = false;
        ua8 ua8Var = this.b;
        switch (b) {
            case 0:
                ua8Var.h0(true);
                return;
            case 1:
                ua8Var.X0(false);
                fg7.e1().edit().putInt("taptostorysoundhint", fg7.e1().getInt("taptostorysoundhint", 0) + 1).apply();
                return;
            case 2:
                ua8Var.Z1.setVisibility(8);
                return;
            case 3:
                if (!ua8Var.z0.H0) {
                    ua8Var.p3 = null;
                    if (ua8Var.x0 == null) {
                        kj5 kj5Var = new kj5(ua8Var.getContext(), 3);
                        kj5Var.o(1.0f, -22.0f);
                        ua8Var.x0 = kj5Var;
                        kj5Var.i(yn2.o(yn2.f(0.13f, -16777216, -1), 240));
                        kj5 kj5Var2 = ua8Var.x0;
                        kj5Var2.V = false;
                        kj5Var2.u(ue6.M0(2131746118, null));
                        ua8Var.x0.setPadding(gl.M(8.0f), 0, gl.M(8.0f), gl.M(1.0f));
                        z98 z98Var = ua8Var.S0;
                        kj5 kj5Var3 = ua8Var.x0;
                        if (ua8Var.n2) {
                            f = 0.0f;
                        } else {
                            f = 56.0f;
                        }
                        z98Var.addView(kj5Var3, rxe.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, f));
                    }
                    ua8Var.x0.w();
                    sja.G(true);
                    return;
                }
                return;
            case 4:
                ua8Var.K0();
                return;
            case 5:
                ((bhb) ua8Var.G1).b(true);
                return;
            case 6:
                ua8Var.H0();
                return;
            case 7:
                ua8Var.A3 = 0L;
                m98 m98Var = ua8Var.R1;
                if (m98Var != null) {
                    m98Var.Q(true);
                    ua8Var.R1.J2();
                    ua8Var.h0(true);
                    return;
                }
                return;
            case 8:
                Activity X = gl.X(ua8Var.getContext());
                if (X != null) {
                    j68 j68Var = new j68(ua8Var, X, (byte) 4);
                    khb khbVar = ((bhb) ua8Var.G1).d;
                    jhb jhbVar = khbVar.A0;
                    if (jhbVar != null) {
                        z = jhbVar.release(j68Var);
                        khbVar.A0 = null;
                    }
                    if (!z) {
                        gl.e3(j68Var, 80L);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                khb khbVar2 = ((bhb) ua8Var.G1).d;
                khbVar2.i1 = false;
                khbVar2.U();
                return;
            case 10:
                ua8Var.E0(null);
                return;
            case 11:
                khb khbVar3 = ua8Var.z0;
                if (khbVar3 != null) {
                    khbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            default:
                ua8Var.J3 = true;
                ua8Var.setActive(false);
                return;
        }
    }
}

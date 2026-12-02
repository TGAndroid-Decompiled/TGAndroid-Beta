package defpackage;

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;
public final class e98 implements Runnable {
    public final byte a;
    public final ya8 b;

    public e98(ya8 ya8Var, byte b) {
        this.a = b;
        this.b = ya8Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        boolean z = false;
        ya8 ya8Var = this.b;
        switch (b) {
            case 0:
                ya8Var.h0(true);
                return;
            case 1:
                ya8Var.X0(false);
                fg7.e1().edit().putInt("taptostorysoundhint", fg7.e1().getInt("taptostorysoundhint", 0) + 1).apply();
                return;
            case 2:
                ya8Var.Z1.setVisibility(8);
                return;
            case 3:
                if (!ya8Var.z0.H0) {
                    ya8Var.p3 = null;
                    if (ya8Var.x0 == null) {
                        kj5 kj5Var = new kj5(ya8Var.getContext(), 3);
                        kj5Var.o(1.0f, -22.0f);
                        ya8Var.x0 = kj5Var;
                        kj5Var.i(yn2.o(yn2.f(0.13f, -16777216, -1), 240));
                        kj5 kj5Var2 = ya8Var.x0;
                        kj5Var2.V = false;
                        kj5Var2.u(ue6.M0(2131746113, null));
                        ya8Var.x0.setPadding(gl.M(8.0f), 0, gl.M(8.0f), gl.M(1.0f));
                        da8 da8Var = ya8Var.S0;
                        kj5 kj5Var3 = ya8Var.x0;
                        if (ya8Var.n2) {
                            f = 0.0f;
                        } else {
                            f = 56.0f;
                        }
                        da8Var.addView(kj5Var3, vxe.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, f));
                    }
                    ya8Var.x0.w();
                    wja.G(true);
                    return;
                }
                return;
            case 4:
                ya8Var.K0();
                return;
            case 5:
                ((fhb) ya8Var.G1).b(true);
                return;
            case 6:
                ya8Var.H0();
                return;
            case 7:
                ya8Var.A3 = 0L;
                q98 q98Var = ya8Var.R1;
                if (q98Var != null) {
                    q98Var.Q(true);
                    ya8Var.R1.K2();
                    ya8Var.h0(true);
                    return;
                }
                return;
            case 8:
                Activity X = gl.X(ya8Var.getContext());
                if (X != null) {
                    n68 n68Var = new n68(ya8Var, X, (byte) 5);
                    ohb ohbVar = ((fhb) ya8Var.G1).d;
                    nhb nhbVar = ohbVar.A0;
                    if (nhbVar != null) {
                        z = nhbVar.release(n68Var);
                        ohbVar.A0 = null;
                    }
                    if (!z) {
                        gl.e3(n68Var, 80L);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                ohb ohbVar2 = ((fhb) ya8Var.G1).d;
                ohbVar2.i1 = false;
                ohbVar2.U();
                return;
            case 10:
                ya8Var.E0(null);
                return;
            case 11:
                ohb ohbVar3 = ya8Var.z0;
                if (ohbVar3 != null) {
                    ohbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            default:
                ya8Var.J3 = true;
                ya8Var.setActive(false);
                return;
        }
    }
}

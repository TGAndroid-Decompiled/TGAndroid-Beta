package defpackage;

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;
public final class t98 implements Runnable {
    public final byte a;
    public final nb8 b;

    public t98(nb8 nb8Var, byte b) {
        this.a = b;
        this.b = nb8Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        boolean z = false;
        nb8 nb8Var = this.b;
        switch (b) {
            case 0:
                nb8Var.j0(true);
                return;
            case 1:
                nb8Var.Z0(false);
                yg7.e1().edit().putInt("taptostorysoundhint", yg7.e1().getInt("taptostorysoundhint", 0) + 1).apply();
                return;
            case 2:
                nb8Var.d2.setVisibility(8);
                return;
            case 3:
                if (!nb8Var.D0.H0) {
                    nb8Var.t3 = null;
                    if (nb8Var.B0 == null) {
                        ek5 ek5Var = new ek5(nb8Var.getContext(), 3);
                        ek5Var.o(1.0f, -22.0f);
                        nb8Var.B0 = ek5Var;
                        ek5Var.i(lo2.o(lo2.f(0.13f, -16777216, -1), 240));
                        ek5 ek5Var2 = nb8Var.B0;
                        ek5Var2.V = false;
                        ek5Var2.u(of6.M0(2131746113, null));
                        nb8Var.B0.setPadding(ol.M(8.0f), 0, ol.M(8.0f), ol.M(1.0f));
                        sa8 sa8Var = nb8Var.W0;
                        ek5 ek5Var3 = nb8Var.B0;
                        if (nb8Var.r2) {
                            f = 0.0f;
                        } else {
                            f = 56.0f;
                        }
                        sa8Var.addView(ek5Var3, sye.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, f));
                    }
                    nb8Var.B0.w();
                    lka.G(true);
                    return;
                }
                return;
            case 4:
                nb8Var.M0();
                return;
            case 5:
                ((xhb) nb8Var.K1).b(true);
                return;
            case 6:
                nb8Var.J0();
                return;
            case 7:
                nb8Var.E3 = 0L;
                fa8 fa8Var = nb8Var.V1;
                if (fa8Var != null) {
                    fa8Var.Q(true);
                    nb8Var.V1.J2();
                    nb8Var.j0(true);
                    return;
                }
                return;
            case 8:
                Activity X = ol.X(nb8Var.getContext());
                if (X != null) {
                    c78 c78Var = new c78(nb8Var, X, (byte) 5);
                    gib gibVar = ((xhb) nb8Var.K1).d;
                    fib fibVar = gibVar.A0;
                    if (fibVar != null) {
                        z = fibVar.release(c78Var);
                        gibVar.A0 = null;
                    }
                    if (!z) {
                        ol.e3(c78Var, 80L);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                gib gibVar2 = ((xhb) nb8Var.K1).d;
                gibVar2.i1 = false;
                gibVar2.U();
                return;
            case 10:
                nb8Var.G0(null);
                return;
            case 11:
                gib gibVar3 = nb8Var.D0;
                if (gibVar3 != null) {
                    gibVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            default:
                nb8Var.N3 = true;
                nb8Var.setActive(false);
                return;
        }
    }
}

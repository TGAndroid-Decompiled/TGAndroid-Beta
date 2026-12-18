package defpackage;

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;
public final class dk8 implements Runnable {
    public final byte a;
    public final xl8 b;

    public dk8(xl8 xl8Var, byte b) {
        this.a = b;
        this.b = xl8Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        boolean z = false;
        xl8 xl8Var = this.b;
        switch (b) {
            case 0:
                xl8Var.b0(true);
                return;
            case 1:
                xl8Var.R0(false);
                ep7.e1().edit().putInt("taptostorysoundhint", ep7.e1().getInt("taptostorysoundhint", 0) + 1).apply();
                return;
            case 2:
                xl8Var.N1.setVisibility(8);
                return;
            case 3:
                if (!xl8Var.n0.K0) {
                    xl8Var.d3 = null;
                    if (xl8Var.l0 == null) {
                        pr5 pr5Var = new pr5(xl8Var.getContext(), 3);
                        pr5Var.p(1.0f, -22.0f);
                        xl8Var.l0 = pr5Var;
                        pr5Var.i(lq2.o(lq2.f(0.13f, -16777216, -1), 240));
                        pr5 pr5Var2 = xl8Var.l0;
                        pr5Var2.b0 = false;
                        pr5Var2.v(on6.M0(2131746005, null));
                        xl8Var.l0.setPadding(cm.M(8.0f), 0, cm.M(8.0f), cm.M(1.0f));
                        el8 el8Var = xl8Var.G0;
                        pr5 pr5Var3 = xl8Var.l0;
                        if (xl8Var.b2) {
                            f = 0.0f;
                        } else {
                            f = 56.0f;
                        }
                        el8Var.addView(pr5Var3, zdf.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, f));
                    }
                    xl8Var.l0.x();
                    hwa.G(true);
                    return;
                }
                return;
            case 4:
                xl8Var.E0();
                return;
            case 5:
                ((bub) xl8Var.u1).b(true);
                return;
            case 6:
                xl8Var.B0();
                return;
            case 7:
                xl8Var.o3 = 0L;
                rk8 rk8Var = xl8Var.F1;
                if (rk8Var != null) {
                    rk8Var.P(true);
                    xl8Var.F1.K2();
                    xl8Var.b0(true);
                    return;
                }
                return;
            case 8:
                Activity X = cm.X(xl8Var.getContext());
                if (X != null) {
                    ik8 ik8Var = new ik8(xl8Var, X, (byte) 1);
                    kub kubVar = ((bub) xl8Var.u1).d;
                    jub jubVar = kubVar.D0;
                    if (jubVar != null) {
                        z = jubVar.release(ik8Var);
                        kubVar.D0 = null;
                    }
                    if (!z) {
                        cm.g3(ik8Var, 80L);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                kub kubVar2 = ((bub) xl8Var.u1).d;
                kubVar2.l1 = false;
                kubVar2.U();
                return;
            case 10:
                xl8Var.y0(null);
                return;
            case 11:
                kub kubVar3 = xl8Var.n0;
                if (kubVar3 != null) {
                    kubVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            default:
                xl8Var.x3 = true;
                xl8Var.setActive(false);
                return;
        }
    }
}

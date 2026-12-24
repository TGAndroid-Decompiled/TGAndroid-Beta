package defpackage;

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;
public final class cf8 implements Runnable {
    public final byte a;
    public final vg8 b;

    public cf8(vg8 vg8Var, byte b) {
        this.a = b;
        this.b = vg8Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        boolean z = false;
        vg8 vg8Var = this.b;
        switch (b) {
            case 0:
                vg8Var.b0(true);
                return;
            case 1:
                vg8Var.R0(false);
                pk7.e1().edit().putInt("taptostorysoundhint", pk7.e1().getInt("taptostorysoundhint", 0) + 1).apply();
                return;
            case 2:
                vg8Var.K1.setVisibility(8);
                return;
            case 3:
                if (!vg8Var.k0.H0) {
                    vg8Var.a3 = null;
                    if (vg8Var.i0 == null) {
                        in5 in5Var = new in5(vg8Var.getContext(), 3);
                        in5Var.o(1.0f, -22.0f);
                        vg8Var.i0 = in5Var;
                        in5Var.i(fp2.p(fp2.f(0.13f, -16777216, -1), 240));
                        in5 in5Var2 = vg8Var.i0;
                        in5Var2.V = false;
                        in5Var2.u(wi6.M0(2131745991, null));
                        vg8Var.i0.setPadding(bm.M(8.0f), 0, bm.M(8.0f), bm.M(1.0f));
                        cg8 cg8Var = vg8Var.D0;
                        in5 in5Var3 = vg8Var.i0;
                        if (vg8Var.Y1) {
                            f = 0.0f;
                        } else {
                            f = 56.0f;
                        }
                        cg8Var.addView(in5Var3, o6f.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, f));
                    }
                    vg8Var.i0.x();
                    hqa.I(true);
                    return;
                }
                return;
            case 4:
                vg8Var.E0();
                return;
            case 5:
                ((hob) vg8Var.r1).b(true);
                return;
            case 6:
                vg8Var.B0();
                return;
            case 7:
                vg8Var.l3 = 0L;
                pf8 pf8Var = vg8Var.C1;
                if (pf8Var != null) {
                    pf8Var.Q(true);
                    vg8Var.C1.I2();
                    vg8Var.b0(true);
                    return;
                }
                return;
            case 8:
                Activity X = bm.X(vg8Var.getContext());
                if (X != null) {
                    b08 b08Var = new b08(vg8Var, X, (byte) 24);
                    qob qobVar = ((hob) vg8Var.r1).d;
                    pob pobVar = qobVar.A0;
                    if (pobVar != null) {
                        z = pobVar.release(b08Var);
                        qobVar.A0 = null;
                    }
                    if (!z) {
                        bm.h3(b08Var, 80L);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                qob qobVar2 = ((hob) vg8Var.r1).d;
                qobVar2.i1 = false;
                qobVar2.U();
                return;
            case 10:
                vg8Var.y0(null);
                return;
            case 11:
                qob qobVar3 = vg8Var.k0;
                if (qobVar3 != null) {
                    qobVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            default:
                vg8Var.u3 = true;
                vg8Var.setActive(false);
                return;
        }
    }
}

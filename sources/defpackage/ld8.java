package defpackage;

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;
public final class ld8 implements Runnable {
    public final byte a;
    public final ef8 b;

    public ld8(ef8 ef8Var, byte b) {
        this.a = b;
        this.b = ef8Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        boolean z = false;
        ef8 ef8Var = this.b;
        switch (b) {
            case 0:
                ef8Var.b0(true);
                return;
            case 1:
                ef8Var.R0(false);
                lj7.e1().edit().putInt("taptostorysoundhint", lj7.e1().getInt("taptostorysoundhint", 0) + 1).apply();
                return;
            case 2:
                ef8Var.K1.setVisibility(8);
                return;
            case 3:
                if (!ef8Var.k0.H0) {
                    ef8Var.a3 = null;
                    if (ef8Var.i0 == null) {
                        um5 um5Var = new um5(ef8Var.getContext(), 3);
                        um5Var.o(1.0f, -22.0f);
                        ef8Var.i0 = um5Var;
                        um5Var.i(hp2.o(hp2.f(0.13f, -16777216, -1), 240));
                        um5 um5Var2 = ef8Var.i0;
                        um5Var2.V = false;
                        um5Var2.u(hi6.M0(2131746041, null));
                        ef8Var.i0.setPadding(bm.M(8.0f), 0, bm.M(8.0f), bm.M(1.0f));
                        ke8 ke8Var = ef8Var.D0;
                        um5 um5Var3 = ef8Var.i0;
                        if (ef8Var.Y1) {
                            f = 0.0f;
                        } else {
                            f = 56.0f;
                        }
                        ke8Var.addView(um5Var3, h3f.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, f));
                    }
                    ef8Var.i0.w();
                    goa.G(true);
                    return;
                }
                return;
            case 4:
                ef8Var.E0();
                return;
            case 5:
                ((emb) ef8Var.r1).b(true);
                return;
            case 6:
                ef8Var.B0();
                return;
            case 7:
                ef8Var.l3 = 0L;
                xd8 xd8Var = ef8Var.C1;
                if (xd8Var != null) {
                    xd8Var.Q(true);
                    ef8Var.C1.H2();
                    ef8Var.b0(true);
                    return;
                }
                return;
            case 8:
                Activity X = bm.X(ef8Var.getContext());
                if (X != null) {
                    g28 g28Var = new g28(ef8Var, X, (byte) 19);
                    nmb nmbVar = ((emb) ef8Var.r1).d;
                    mmb mmbVar = nmbVar.A0;
                    if (mmbVar != null) {
                        z = mmbVar.release(g28Var);
                        nmbVar.A0 = null;
                    }
                    if (!z) {
                        bm.g3(g28Var, 80L);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                nmb nmbVar2 = ((emb) ef8Var.r1).d;
                nmbVar2.i1 = false;
                nmbVar2.U();
                return;
            case 10:
                ef8Var.y0(null);
                return;
            case 11:
                nmb nmbVar3 = ef8Var.k0;
                if (nmbVar3 != null) {
                    nmbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            default:
                ef8Var.u3 = true;
                ef8Var.setActive(false);
                return;
        }
    }
}

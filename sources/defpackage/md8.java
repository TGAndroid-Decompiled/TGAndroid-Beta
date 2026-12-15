package defpackage;

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;
public final class md8 implements Runnable {
    public final byte a;
    public final ff8 b;

    public md8(ff8 ff8Var, byte b) {
        this.a = b;
        this.b = ff8Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        boolean z = false;
        ff8 ff8Var = this.b;
        switch (b) {
            case 0:
                ff8Var.b0(true);
                return;
            case 1:
                ff8Var.R0(false);
                mj7.e1().edit().putInt("taptostorysoundhint", mj7.e1().getInt("taptostorysoundhint", 0) + 1).apply();
                return;
            case 2:
                ff8Var.K1.setVisibility(8);
                return;
            case 3:
                if (!ff8Var.k0.H0) {
                    ff8Var.a3 = null;
                    if (ff8Var.i0 == null) {
                        vm5 vm5Var = new vm5(ff8Var.getContext(), 3);
                        vm5Var.o(1.0f, -22.0f);
                        ff8Var.i0 = vm5Var;
                        vm5Var.i(hp2.o(hp2.f(0.13f, -16777216, -1), 240));
                        vm5 vm5Var2 = ff8Var.i0;
                        vm5Var2.V = false;
                        vm5Var2.u(ii6.M0(2131746041, null));
                        ff8Var.i0.setPadding(bm.M(8.0f), 0, bm.M(8.0f), bm.M(1.0f));
                        le8 le8Var = ff8Var.D0;
                        vm5 vm5Var3 = ff8Var.i0;
                        if (ff8Var.Y1) {
                            f = 0.0f;
                        } else {
                            f = 56.0f;
                        }
                        le8Var.addView(vm5Var3, j3f.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, f));
                    }
                    ff8Var.i0.w();
                    hoa.G(true);
                    return;
                }
                return;
            case 4:
                ff8Var.E0();
                return;
            case 5:
                ((hmb) ff8Var.r1).b(true);
                return;
            case 6:
                ff8Var.B0();
                return;
            case 7:
                ff8Var.l3 = 0L;
                yd8 yd8Var = ff8Var.C1;
                if (yd8Var != null) {
                    yd8Var.Q(true);
                    ff8Var.C1.H2();
                    ff8Var.b0(true);
                    return;
                }
                return;
            case 8:
                Activity X = bm.X(ff8Var.getContext());
                if (X != null) {
                    h28 h28Var = new h28(ff8Var, X, (byte) 19);
                    qmb qmbVar = ((hmb) ff8Var.r1).d;
                    pmb pmbVar = qmbVar.A0;
                    if (pmbVar != null) {
                        z = pmbVar.release(h28Var);
                        qmbVar.A0 = null;
                    }
                    if (!z) {
                        bm.g3(h28Var, 80L);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                qmb qmbVar2 = ((hmb) ff8Var.r1).d;
                qmbVar2.i1 = false;
                qmbVar2.U();
                return;
            case 10:
                ff8Var.y0(null);
                return;
            case 11:
                qmb qmbVar3 = ff8Var.k0;
                if (qmbVar3 != null) {
                    qmbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            default:
                ff8Var.u3 = true;
                ff8Var.setActive(false);
                return;
        }
    }
}

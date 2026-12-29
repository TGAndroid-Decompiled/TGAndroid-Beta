package defpackage;

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;
public final class bf8 implements Runnable {
    public final byte a;
    public final tg8 b;

    public bf8(tg8 tg8Var, byte b) {
        this.a = b;
        this.b = tg8Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        boolean z = false;
        tg8 tg8Var = this.b;
        switch (b) {
            case 0:
                tg8Var.b0(true);
                return;
            case 1:
                tg8Var.R0(false);
                mk7.g1().edit().putInt("taptostorysoundhint", mk7.g1().getInt("taptostorysoundhint", 0) + 1).apply();
                return;
            case 2:
                tg8Var.N1.setVisibility(8);
                return;
            case 3:
                if (!tg8Var.n0.K0) {
                    tg8Var.d3 = null;
                    if (tg8Var.l0 == null) {
                        an5 an5Var = new an5(tg8Var.getContext(), 3);
                        an5Var.p(1.0f, -22.0f);
                        tg8Var.l0 = an5Var;
                        an5Var.i(so2.p(so2.f(0.13f, -16777216, -1), 240));
                        an5 an5Var2 = tg8Var.l0;
                        an5Var2.b0 = false;
                        an5Var2.v(fj6.M0(2131745930, null));
                        tg8Var.l0.setPadding(nm.M(8.0f), 0, nm.M(8.0f), nm.M(1.0f));
                        ag8 ag8Var = tg8Var.G0;
                        an5 an5Var3 = tg8Var.l0;
                        if (tg8Var.b2) {
                            f = 0.0f;
                        } else {
                            f = 56.0f;
                        }
                        ag8Var.addView(an5Var3, euh.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, f));
                    }
                    tg8Var.l0.y();
                    apa.I(true);
                    return;
                }
                return;
            case 4:
                tg8Var.E0();
                return;
            case 5:
                ((cmb) tg8Var.u1).b(true);
                return;
            case 6:
                tg8Var.B0();
                return;
            case 7:
                tg8Var.o3 = 0L;
                nf8 nf8Var = tg8Var.F1;
                if (nf8Var != null) {
                    nf8Var.Q(true);
                    tg8Var.F1.Q2();
                    tg8Var.b0(true);
                    return;
                }
                return;
            case 8:
                Activity X = nm.X(tg8Var.getContext());
                if (X != null) {
                    oc8 oc8Var = new oc8(tg8Var, X, (byte) 6);
                    lmb lmbVar = ((cmb) tg8Var.u1).d;
                    kmb kmbVar = lmbVar.D0;
                    if (kmbVar != null) {
                        z = kmbVar.release(oc8Var);
                        lmbVar.D0 = null;
                    }
                    if (!z) {
                        nm.i3(oc8Var, 80L);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                lmb lmbVar2 = ((cmb) tg8Var.u1).d;
                lmbVar2.l1 = false;
                lmbVar2.U();
                return;
            case 10:
                tg8Var.y0(null);
                return;
            case 11:
                lmb lmbVar3 = tg8Var.n0;
                if (lmbVar3 != null) {
                    lmbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            default:
                tg8Var.x3 = true;
                tg8Var.setActive(false);
                return;
        }
    }
}

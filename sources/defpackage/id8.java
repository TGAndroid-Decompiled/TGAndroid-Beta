package defpackage;

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;
public final class id8 implements Runnable {
    public final byte a;
    public final bf8 b;

    public id8(bf8 bf8Var, byte b) {
        this.a = b;
        this.b = bf8Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        boolean z = false;
        bf8 bf8Var = this.b;
        switch (b) {
            case 0:
                bf8Var.b0(true);
                return;
            case 1:
                bf8Var.R0(false);
                gj7.g1().edit().putInt("taptostorysoundhint", gj7.g1().getInt("taptostorysoundhint", 0) + 1).apply();
                return;
            case 2:
                bf8Var.N1.setVisibility(8);
                return;
            case 3:
                if (!bf8Var.n0.K0) {
                    bf8Var.d3 = null;
                    if (bf8Var.l0 == null) {
                        ym5 ym5Var = new ym5(bf8Var.getContext(), 3);
                        ym5Var.p(1.0f, -22.0f);
                        bf8Var.l0 = ym5Var;
                        ym5Var.i(ro2.p(ro2.f(0.13f, -16777216, -1), 240));
                        ym5 ym5Var2 = bf8Var.l0;
                        ym5Var2.b0 = false;
                        ym5Var2.v(ki6.M0(2131745963, null));
                        bf8Var.l0.setPadding(nm.M(8.0f), 0, nm.M(8.0f), nm.M(1.0f));
                        ie8 ie8Var = bf8Var.G0;
                        ym5 ym5Var3 = bf8Var.l0;
                        if (bf8Var.b2) {
                            f = 0.0f;
                        } else {
                            f = 56.0f;
                        }
                        ie8Var.addView(ym5Var3, nqh.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, f));
                    }
                    bf8Var.l0.y();
                    fna.I(true);
                    return;
                }
                return;
            case 4:
                bf8Var.E0();
                return;
            case 5:
                ((hkb) bf8Var.u1).b(true);
                return;
            case 6:
                bf8Var.B0();
                return;
            case 7:
                bf8Var.o3 = 0L;
                vd8 vd8Var = bf8Var.F1;
                if (vd8Var != null) {
                    vd8Var.Q(true);
                    bf8Var.F1.Q2();
                    bf8Var.b0(true);
                    return;
                }
                return;
            case 8:
                Activity X = nm.X(bf8Var.getContext());
                if (X != null) {
                    nd8 nd8Var = new nd8(bf8Var, X, (byte) 1);
                    qkb qkbVar = ((hkb) bf8Var.u1).d;
                    pkb pkbVar = qkbVar.D0;
                    if (pkbVar != null) {
                        z = pkbVar.release(nd8Var);
                        qkbVar.D0 = null;
                    }
                    if (!z) {
                        nm.i3(nd8Var, 80L);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                qkb qkbVar2 = ((hkb) bf8Var.u1).d;
                qkbVar2.l1 = false;
                qkbVar2.U();
                return;
            case 10:
                bf8Var.y0(null);
                return;
            case 11:
                qkb qkbVar3 = bf8Var.n0;
                if (qkbVar3 != null) {
                    qkbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            default:
                bf8Var.x3 = true;
                bf8Var.setActive(false);
                return;
        }
    }
}

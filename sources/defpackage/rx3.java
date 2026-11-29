package defpackage;

import android.content.Context;
public final class rx3 extends c04 {
    public final ux3 g0;

    public rx3(ux3 ux3Var, Context context, wqb wqbVar) {
        super(context, wqbVar, false, false, false, true, 0, null, brb.v0(brb.v6, wqbVar), false);
        this.g0 = ux3Var;
    }

    @Override
    public final boolean h(int i) {
        int i2;
        int paddingTop;
        xx3 xx3Var;
        ux3 ux3Var = this.g0;
        jx3 jx3Var = ux3Var.b;
        tx3 tx3Var = ux3Var.c;
        yx3 yx3Var = ux3Var.f;
        int i3 = 0;
        if (this.d) {
            return false;
        }
        if (yx3Var != null && (xx3Var = yx3Var.h) != null) {
            if (xx3Var.getSelectedCategory() != null) {
                int i4 = jx3.q3;
                jx3Var.B1(0, 0);
                yx3Var.h.K1(null);
            }
            yx3Var.h.I1();
            yx3Var.b();
        }
        if (tx3Var != null) {
            tx3Var.D(null);
        }
        while (true) {
            if (i3 < tx3Var.E.size()) {
                i2 = tx3Var.E.keyAt(i3);
                if (tx3Var.E.valueAt(i3) == i) {
                    break;
                }
                i3++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= 0) {
            float f = ux3Var.n;
            if (f >= 0.0f) {
                paddingTop = jx3Var.getPaddingTop();
            } else {
                f = ux3Var.b();
                ux3Var.n = f;
                paddingTop = jx3Var.getPaddingTop();
            }
            int L = ((int) (f + paddingTop)) - hm.L(102.0f);
            int i5 = jx3.q3;
            jx3Var.B1(i2, L);
        }
        return true;
    }
}

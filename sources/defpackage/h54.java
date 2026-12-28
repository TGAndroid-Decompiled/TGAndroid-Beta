package defpackage;

import android.content.Context;
public final class h54 extends tab {
    public final byte K3;
    public final h34 L3;

    public h54(h34 h34Var, Context context, int i, wie wieVar, int i2) {
        super(i, wieVar, context);
        this.L3 = h34Var;
        this.K3 = i2;
    }

    @Override
    public final boolean K1() {
        return crh.e(8200);
    }

    @Override
    public final void Q1(int i) {
        boolean z;
        o34 o34Var;
        a44 a44Var;
        super.Q1(i);
        h34 h34Var = this.L3;
        t54 t54Var = h34Var.K;
        h54 h54Var = h34Var.r;
        boolean z2 = true;
        if (h54Var.getSelectedCategory() == null) {
            z = true;
        } else {
            z = false;
        }
        int i2 = t54.W2;
        t54Var.L(z);
        byte b = this.K3;
        if (b == 1 && (a44Var = t54Var.M) != null) {
            if (h54Var.getSelectedCategory() != null) {
                z2 = false;
            }
            a44Var.n(z2);
        } else if (b == 0 && (o34Var = t54Var.F0) != null) {
            if (h54Var.getSelectedCategory() != null) {
                z2 = false;
            }
            o34Var.s0 = z2;
            o34Var.invalidate();
        }
        h34Var.g(false);
    }
}

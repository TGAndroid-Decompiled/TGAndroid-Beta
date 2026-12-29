package defpackage;

import android.content.Context;
public final class i54 extends mcb {
    public final byte K3;
    public final i34 L3;

    public i54(i34 i34Var, Context context, int i, ule uleVar, int i2) {
        super(i, uleVar, context);
        this.L3 = i34Var;
        this.K3 = i2;
    }

    @Override
    public final boolean K1() {
        return tuh.e(8200);
    }

    @Override
    public final void Q1(int i) {
        boolean z;
        p34 p34Var;
        b44 b44Var;
        super.Q1(i);
        i34 i34Var = this.L3;
        u54 u54Var = i34Var.K;
        i54 i54Var = i34Var.r;
        boolean z2 = true;
        if (i54Var.getSelectedCategory() == null) {
            z = true;
        } else {
            z = false;
        }
        int i2 = u54.W2;
        u54Var.L(z);
        byte b = this.K3;
        if (b == 1 && (b44Var = u54Var.M) != null) {
            if (i54Var.getSelectedCategory() != null) {
                z2 = false;
            }
            b44Var.n(z2);
        } else if (b == 0 && (p34Var = u54Var.F0) != null) {
            if (i54Var.getSelectedCategory() != null) {
                z2 = false;
            }
            p34Var.s0 = z2;
            p34Var.invalidate();
        }
        i34Var.g(false);
    }
}

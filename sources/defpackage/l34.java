package defpackage;

import android.content.Context;
public final class l34 extends l5b {
    public final byte K3;
    public final o14 L3;

    public l34(o14 o14Var, Context context, int i, wue wueVar, int i2) {
        super(i, wueVar, context);
        this.L3 = o14Var;
        this.K3 = i2;
    }

    @Override
    public final boolean K1() {
        return a3i.e(8200);
    }

    @Override
    public final void Q1(int i) {
        boolean z;
        v14 v14Var;
        ry3 ry3Var;
        super.Q1(i);
        o14 o14Var = this.L3;
        w34 w34Var = o14Var.K;
        l34 l34Var = o14Var.r;
        boolean z2 = true;
        if (l34Var.getSelectedCategory() == null) {
            z = true;
        } else {
            z = false;
        }
        int i2 = w34.W2;
        w34Var.K(z);
        byte b = this.K3;
        if (b == 1 && (ry3Var = w34Var.M) != null) {
            if (l34Var.getSelectedCategory() != null) {
                z2 = false;
            }
            ry3Var.n(z2);
        } else if (b == 0 && (v14Var = w34Var.F0) != null) {
            if (l34Var.getSelectedCategory() != null) {
                z2 = false;
            }
            v14Var.s0 = z2;
            v14Var.invalidate();
        }
        o14Var.g(false);
    }
}

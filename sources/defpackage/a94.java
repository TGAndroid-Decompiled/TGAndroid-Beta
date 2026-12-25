package defpackage;

import android.content.Context;
public final class a94 extends jlb {
    public final byte K3;
    public final b94 L3;

    public a94(b94 b94Var, Context context, int i, z6c z6cVar, int i2) {
        super(i, z6cVar, context);
        this.L3 = b94Var;
        this.K3 = i2;
    }

    @Override
    public final boolean K1() {
        return ml6.e(8200);
    }

    @Override
    public final void Q1(int i) {
        boolean z;
        b74 b74Var;
        t74 t74Var;
        super.Q1(i);
        b94 b94Var = this.L3;
        n94 n94Var = b94Var.K;
        a94 a94Var = b94Var.r;
        boolean z2 = true;
        if (a94Var.getSelectedCategory() == null) {
            z = true;
        } else {
            z = false;
        }
        int i2 = n94.W2;
        n94Var.L(z);
        byte b = this.K3;
        if (b == 1 && (t74Var = n94Var.M) != null) {
            if (a94Var.getSelectedCategory() != null) {
                z2 = false;
            }
            t74Var.n(z2);
        } else if (b == 0 && (b74Var = n94Var.F0) != null) {
            if (a94Var.getSelectedCategory() != null) {
                z2 = false;
            }
            b74Var.s0 = z2;
            b74Var.invalidate();
        }
        b94Var.g(false);
    }
}

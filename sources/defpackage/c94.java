package defpackage;

import android.content.Context;
public final class c94 extends imb {
    public final byte K3;
    public final d94 L3;

    public c94(d94 d94Var, Context context, int i, h8c h8cVar, int i2) {
        super(i, h8cVar, context);
        this.L3 = d94Var;
        this.K3 = i2;
    }

    @Override
    public final boolean J1() {
        return ol6.e(8200);
    }

    @Override
    public final void P1(int i) {
        boolean z;
        d74 d74Var;
        v74 v74Var;
        super.P1(i);
        d94 d94Var = this.L3;
        p94 p94Var = d94Var.K;
        c94 c94Var = d94Var.r;
        boolean z2 = true;
        if (c94Var.getSelectedCategory() == null) {
            z = true;
        } else {
            z = false;
        }
        int i2 = p94.W2;
        p94Var.L(z);
        byte b = this.K3;
        if (b == 1 && (v74Var = p94Var.M) != null) {
            if (c94Var.getSelectedCategory() != null) {
                z2 = false;
            }
            v74Var.n(z2);
        } else if (b == 0 && (d74Var = p94Var.F0) != null) {
            if (c94Var.getSelectedCategory() != null) {
                z2 = false;
            }
            d74Var.s0 = z2;
            d74Var.invalidate();
        }
        d94Var.g(false);
    }
}

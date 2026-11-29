package defpackage;

import android.content.Context;
import android.view.View;
public final class u72 extends w66 {
    public final r32 r;

    public u72(r32 r32Var, Context context) {
        super(context);
        this.r = r32Var;
    }

    @Override
    public final int k(int i, View view) {
        int i2;
        d82 d82Var = (d82) this.r.V;
        if (d82Var.W0) {
            i = -1;
        }
        int k = super.k(i, view);
        if (d82Var.W0) {
            k += hm.L(160.0f);
        }
        if (!d82Var.W0) {
            k = mk9.f(7.0f, d82Var.S0 - hm.m, k);
        }
        if (d82Var.W0 && k == 0 && (i2 = d82Var.X0) >= 0) {
            d82Var.k0(i2);
            d82Var.X0 = -1;
        }
        d82Var.W0 = false;
        return k;
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

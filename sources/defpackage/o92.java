package defpackage;

import android.content.Context;
import android.view.View;
public final class o92 extends vg6 {
    public final f52 r;

    public o92(f52 f52Var, Context context) {
        super(context);
        this.r = f52Var;
    }

    @Override
    public final int k(int i, View view) {
        int i2;
        y92 y92Var = (y92) this.r.V;
        if (y92Var.k1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (y92Var.k1) {
            k += cm.M(160.0f);
        }
        if (!y92Var.k1) {
            k = le9.g(7.0f, y92Var.g1 - y92Var.d.W.c, k);
        }
        if (y92Var.k1 && k == 0 && (i2 = y92Var.l1) >= 0) {
            y92Var.y0(i2);
            y92Var.l1 = -1;
        }
        y92Var.k1 = false;
        return k;
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

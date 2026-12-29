package defpackage;

import android.content.Context;
import android.view.View;
public final class f82 extends yb6 {
    public final y32 r;

    public f82(y32 y32Var, Context context) {
        super(context);
        this.r = y32Var;
    }

    @Override
    public final int k(int i, View view) {
        int i2;
        p82 p82Var = (p82) this.r.V;
        if (p82Var.k1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (p82Var.k1) {
            k += nm.M(160.0f);
        }
        if (!p82Var.k1) {
            k = y69.f(7.0f, p82Var.g1 - p82Var.d.W.c, k);
        }
        if (p82Var.k1 && k == 0 && (i2 = p82Var.l1) >= 0) {
            p82Var.z0(i2);
            p82Var.l1 = -1;
        }
        p82Var.k1 = false;
        return k;
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

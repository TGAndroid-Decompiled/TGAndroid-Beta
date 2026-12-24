package defpackage;

import android.content.Context;
import android.view.View;
public final class la2 extends ei6 {
    public final c62 r;

    public la2(c62 c62Var, Context context) {
        super(context);
        this.r = c62Var;
    }

    @Override
    public final int k(int i, View view) {
        int i2;
        va2 va2Var = (va2) this.r.V;
        if (va2Var.k1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (va2Var.k1) {
            k += cn.M(160.0f);
        }
        if (!va2Var.k1) {
            k = dg9.f(7.0f, va2Var.g1 - va2Var.d.W.c, k);
        }
        if (va2Var.k1 && k == 0 && (i2 = va2Var.l1) >= 0) {
            va2Var.z0(i2);
            va2Var.l1 = -1;
        }
        va2Var.k1 = false;
        return k;
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

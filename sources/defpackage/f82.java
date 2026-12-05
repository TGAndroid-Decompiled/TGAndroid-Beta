package defpackage;

import android.content.Context;
import android.view.View;
public final class f82 extends h96 {
    public final y32 r;

    public f82(y32 y32Var, Context context) {
        super(context);
        this.r = y32Var;
    }

    @Override
    public final int k(int i, View view) {
        int i2;
        o82 o82Var = (o82) this.r.V;
        if (o82Var.h1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (o82Var.h1) {
            k += pl.M(160.0f);
        }
        if (!o82Var.h1) {
            k = io9.f(7.0f, o82Var.d1 - o82Var.d.T.c, k);
        }
        if (o82Var.h1 && k == 0 && (i2 = o82Var.i1) >= 0) {
            o82Var.y0(i2);
            o82Var.i1 = -1;
        }
        o82Var.h1 = false;
        return k;
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

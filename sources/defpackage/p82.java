package defpackage;

import android.content.Context;
import android.view.View;
public final class p82 extends h96 {
    public final y32 r;

    public p82(y32 y32Var, Context context) {
        super(context);
        this.r = y32Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        t82 t82Var = (t82) this.r.V;
        return io9.f(8.0f, t82Var.L.getPaddingTop() - t82Var.d.T.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

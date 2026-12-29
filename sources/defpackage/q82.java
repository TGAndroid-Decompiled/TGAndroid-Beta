package defpackage;

import android.content.Context;
import android.view.View;
public final class q82 extends yb6 {
    public final y32 r;

    public q82(y32 y32Var, Context context) {
        super(context);
        this.r = y32Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        u82 u82Var = (u82) this.r.V;
        return y69.f(8.0f, u82Var.O.getPaddingTop() - u82Var.d.W.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

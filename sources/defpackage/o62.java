package defpackage;

import android.content.Context;
import android.view.View;
public final class o62 extends yh6 {
    public final v52 r;

    public o62(v52 v52Var, Context context) {
        super(context);
        this.r = v52Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        z62 z62Var = (z62) this.r.V;
        return de9.f(56.0f, z62Var.N.getPaddingTop() - z62Var.d.W.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
public final class u52 extends yh6 {
    public final v52 r;

    public u52(v52 v52Var, Context context) {
        super(context);
        this.r = v52Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        g62 g62Var = (g62) this.r.V;
        return de9.f(8.0f, g62Var.O.getPaddingTop() - g62Var.d.W.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

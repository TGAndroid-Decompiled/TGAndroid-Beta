package defpackage;

import android.content.Context;
import android.view.View;
public final class v62 extends ei6 {
    public final c62 r;

    public v62(c62 c62Var, Context context) {
        super(context);
        this.r = c62Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        g72 g72Var = (g72) this.r.V;
        return dg9.f(56.0f, g72Var.N.getPaddingTop() - g72Var.d.W.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

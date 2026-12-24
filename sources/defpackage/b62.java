package defpackage;

import android.content.Context;
import android.view.View;
public final class b62 extends ei6 {
    public final c62 r;

    public b62(c62 c62Var, Context context) {
        super(context);
        this.r = c62Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        n62 n62Var = (n62) this.r.V;
        return dg9.f(8.0f, n62Var.O.getPaddingTop() - n62Var.d.W.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

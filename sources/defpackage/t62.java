package defpackage;

import android.content.Context;
import android.view.View;
public final class t62 extends ci6 {
    public final a62 r;

    public t62(a62 a62Var, Context context) {
        super(context);
        this.r = a62Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        e72 e72Var = (e72) this.r.V;
        return hd9.f(56.0f, e72Var.N.getPaddingTop() - e72Var.d.W.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

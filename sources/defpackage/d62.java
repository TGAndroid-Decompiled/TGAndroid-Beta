package defpackage;

import android.content.Context;
import android.view.View;
public final class d62 extends qa6 {
    public final d42 r;

    public d62(d42 d42Var, Context context) {
        super(context);
        this.r = d42Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        i62 i62Var = (i62) this.r.V;
        return k - (i62Var.g0.getPaddingTop() - (i62Var.I0 - i62Var.H0));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 2;
    }
}

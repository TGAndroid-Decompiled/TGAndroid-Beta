package defpackage;

import android.content.Context;
import android.view.View;
public final class c42 extends mb6 {
    public final d42 r;

    public c42(d42 d42Var, Context context) {
        super(context);
        this.r = d42Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        o42 o42Var = (o42) this.r.V;
        return ms9.f(8.0f, o42Var.L.getPaddingTop() - o42Var.d.T.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
public final class u82 extends m96 {
    public final d42 r;

    public u82(d42 d42Var, Context context) {
        super(context);
        this.r = d42Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        y82 y82Var = (y82) this.r.V;
        return to9.f(8.0f, y82Var.L.getPaddingTop() - y82Var.d.T.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

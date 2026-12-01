package defpackage;

import android.content.Context;
import android.view.View;
public final class c82 extends b86 {
    public final l32 r;

    public c82(l32 l32Var, Context context) {
        super(context);
        this.r = l32Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        g82 g82Var = (g82) this.r.V;
        return jm9.f(8.0f, g82Var.L.getPaddingTop() - g82Var.d.T.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

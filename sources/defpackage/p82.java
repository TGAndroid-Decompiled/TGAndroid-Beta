package defpackage;

import android.content.Context;
import android.view.View;
public final class p82 extends ub6 {
    public final x32 r;

    public p82(x32 x32Var, Context context) {
        super(context);
        this.r = x32Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        t82 t82Var = (t82) this.r.V;
        return g59.f(8.0f, t82Var.O.getPaddingTop() - t82Var.d.W.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

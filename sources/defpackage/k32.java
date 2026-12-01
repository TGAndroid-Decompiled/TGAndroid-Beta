package defpackage;

import android.content.Context;
import android.view.View;
public final class k32 extends b86 {
    public final l32 r;

    public k32(l32 l32Var, Context context) {
        super(context);
        this.r = l32Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        w32 w32Var = (w32) this.r.V;
        return jm9.f(8.0f, w32Var.L.getPaddingTop() - w32Var.d.T.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

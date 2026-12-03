package defpackage;

import android.content.Context;
import android.view.View;
public final class q82 extends x86 {
    public final z32 r;

    public q82(z32 z32Var, Context context) {
        super(context);
        this.r = z32Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        u82 u82Var = (u82) this.r.V;
        return ep9.f(8.0f, u82Var.L.getPaddingTop() - u82Var.d.T.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

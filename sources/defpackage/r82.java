package defpackage;

import android.content.Context;
import android.view.View;
public final class r82 extends dc6 {
    public final x32 r;

    public r82(x32 x32Var, Context context) {
        super(context);
        this.r = x32Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        v82 v82Var = (v82) this.r.V;
        return nu9.f(8.0f, v82Var.L.getPaddingTop() - v82Var.d.T.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

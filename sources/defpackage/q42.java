package defpackage;

import android.content.Context;
import android.view.View;
public final class q42 extends dc6 {
    public final x32 r;

    public q42(x32 x32Var, Context context) {
        super(context);
        this.r = x32Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        b52 b52Var = (b52) this.r.V;
        return nu9.f(56.0f, b52Var.K.getPaddingTop() - b52Var.d.T.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

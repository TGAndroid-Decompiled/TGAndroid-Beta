package defpackage;

import android.content.Context;
import android.view.View;
public final class r42 extends v86 {
    public final y32 r;

    public r42(y32 y32Var, Context context) {
        super(context);
        this.r = y32Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        c52 c52Var = (c52) this.r.V;
        return cn9.f(56.0f, c52Var.K.getPaddingTop() - c52Var.d.T.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
public final class e42 extends b86 {
    public final l32 r;

    public e42(l32 l32Var, Context context) {
        super(context);
        this.r = l32Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        p42 p42Var = (p42) this.r.V;
        return nm9.f(56.0f, p42Var.K.getPaddingTop() - p42Var.d.T.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

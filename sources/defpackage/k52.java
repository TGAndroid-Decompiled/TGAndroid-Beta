package defpackage;

import android.content.Context;
import android.view.View;
public final class k52 extends b86 {
    public final l32 r;

    public k52(l32 l32Var, Context context) {
        super(context);
        this.r = l32Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        p52 p52Var = (p52) this.r.V;
        return k - (p52Var.g0.getPaddingTop() - (p52Var.I0 - p52Var.H0));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 2;
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
public final class p52 extends w66 {
    public final r32 r;

    public p52(r32 r32Var, Context context) {
        super(context);
        this.r = r32Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        t52 t52Var = (t52) this.r.V;
        return k - (t52Var.M.getPaddingTop() - (t52Var.r0 - t52Var.q0));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 2;
    }
}

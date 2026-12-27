package defpackage;

import android.content.Context;
import android.view.View;
public final class pa2 extends yh6 {
    public final v52 r;

    public pa2(v52 v52Var, Context context) {
        super(context);
        this.r = v52Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        ta2 ta2Var = (ta2) this.r.V;
        return de9.f(8.0f, ta2Var.O.getPaddingTop() - ta2Var.d.W.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

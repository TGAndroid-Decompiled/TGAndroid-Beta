package defpackage;

import android.content.Context;
import android.view.View;
public final class v72 extends yh6 {
    public final v52 r;

    public v72(v52 v52Var, Context context) {
        super(context);
        this.r = v52Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        a82 a82Var = (a82) this.r.V;
        return k - (a82Var.j0.getPaddingTop() - (a82Var.L0 - a82Var.K0));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 2;
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
public final class a82 extends ci6 {
    public final a62 r;

    public a82(a62 a62Var, Context context) {
        super(context);
        this.r = a62Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        f82 f82Var = (f82) this.r.V;
        return k - (f82Var.j0.getPaddingTop() - (f82Var.L0 - f82Var.K0));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 2;
    }
}

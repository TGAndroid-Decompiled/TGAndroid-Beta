package defpackage;

import android.content.Context;
import android.view.View;
public final class c82 extends ei6 {
    public final c62 r;

    public c82(c62 c62Var, Context context) {
        super(context);
        this.r = c62Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        h82 h82Var = (h82) this.r.V;
        return k - (h82Var.j0.getPaddingTop() - (h82Var.L0 - h82Var.K0));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 2;
    }
}

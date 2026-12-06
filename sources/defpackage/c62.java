package defpackage;

import android.content.Context;
import android.view.View;
public final class c62 extends m96 {
    public final d42 r;

    public c62(d42 d42Var, Context context) {
        super(context);
        this.r = d42Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        h62 h62Var = (h62) this.r.V;
        return k - (h62Var.g0.getPaddingTop() - (h62Var.I0 - h62Var.H0));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 2;
    }
}

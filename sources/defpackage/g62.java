package defpackage;

import android.content.Context;
import android.view.View;
public final class g62 extends sa6 {
    public final h42 r;

    public g62(h42 h42Var, Context context) {
        super(context);
        this.r = h42Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        l62 l62Var = (l62) this.r.V;
        return k - (l62Var.g0.getPaddingTop() - (l62Var.I0 - l62Var.H0));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 2;
    }
}

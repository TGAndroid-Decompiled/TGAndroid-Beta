package defpackage;

import android.content.Context;
import android.view.View;
public final class g42 extends sa6 {
    public final h42 r;

    public g42(h42 h42Var, Context context) {
        super(context);
        this.r = h42Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        s42 s42Var = (s42) this.r.V;
        return op9.f(8.0f, s42Var.L.getPaddingTop() - s42Var.d.T.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
public final class a52 extends sa6 {
    public final h42 r;

    public a52(h42 h42Var, Context context) {
        super(context);
        this.r = h42Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        l52 l52Var = (l52) this.r.V;
        return op9.f(56.0f, l52Var.K.getPaddingTop() - l52Var.d.T.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

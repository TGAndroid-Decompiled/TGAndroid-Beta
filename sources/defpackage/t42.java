package defpackage;

import android.content.Context;
import android.view.View;
public final class t42 extends b66 {
    public final v22 r;

    public t42(v22 v22Var, Context context) {
        super(context);
        this.r = v22Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        x42 x42Var = (x42) this.r.V;
        return k - (x42Var.M.getPaddingTop() - (x42Var.r0 - x42Var.q0));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 2;
    }
}

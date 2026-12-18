package defpackage;

import android.content.Context;
import android.view.View;
public final class e52 extends vg6 {
    public final f52 r;

    public e52(f52 f52Var, Context context) {
        super(context);
        this.r = f52Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        q52 q52Var = (q52) this.r.V;
        return le9.g(8.0f, q52Var.O.getPaddingTop() - q52Var.d.W.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

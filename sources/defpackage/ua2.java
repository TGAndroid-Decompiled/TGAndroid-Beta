package defpackage;

import android.content.Context;
import android.view.View;
public final class ua2 extends ci6 {
    public final a62 r;

    public ua2(a62 a62Var, Context context) {
        super(context);
        this.r = a62Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        ya2 ya2Var = (ya2) this.r.V;
        return hd9.f(8.0f, ya2Var.O.getPaddingTop() - ya2Var.d.W.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

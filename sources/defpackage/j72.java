package defpackage;

import android.content.Context;
import android.view.View;
public final class j72 extends m86 {
    public final u22 r;

    public j72(u22 u22Var, Context context) {
        super(context);
        this.r = u22Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        n72 n72Var = (n72) this.r.V;
        return dd8.e(8.0f, n72Var.O.getPaddingTop() - n72Var.d.W.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

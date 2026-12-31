package defpackage;

import android.content.Context;
import android.view.View;
public final class n32 extends m86 {
    public final u22 r;

    public n32(u22 u22Var, Context context) {
        super(context);
        this.r = u22Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        y32 y32Var = (y32) this.r.V;
        return dd8.e(56.0f, y32Var.N.getPaddingTop() - y32Var.d.W.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

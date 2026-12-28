package defpackage;

import android.content.Context;
import android.view.View;
public final class v52 extends ub6 {
    public final x32 r;

    public v52(x32 x32Var, Context context) {
        super(context);
        this.r = x32Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        a62 a62Var = (a62) this.r.V;
        return k - (a62Var.j0.getPaddingTop() - (a62Var.L0 - a62Var.K0));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 2;
    }
}

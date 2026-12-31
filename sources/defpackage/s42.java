package defpackage;

import android.content.Context;
import android.view.View;
public final class s42 extends m86 {
    public final u22 r;

    public s42(u22 u22Var, Context context) {
        super(context);
        this.r = u22Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        x42 x42Var = (x42) this.r.V;
        return k - (x42Var.j0.getPaddingTop() - (x42Var.L0 - x42Var.K0));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 2;
    }
}

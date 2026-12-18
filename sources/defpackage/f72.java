package defpackage;

import android.content.Context;
import android.view.View;
public final class f72 extends vg6 {
    public final f52 r;

    public f72(f52 f52Var, Context context) {
        super(context);
        this.r = f52Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        k72 k72Var = (k72) this.r.V;
        return k - (k72Var.j0.getPaddingTop() - (k72Var.L0 - k72Var.K0));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 2;
    }
}

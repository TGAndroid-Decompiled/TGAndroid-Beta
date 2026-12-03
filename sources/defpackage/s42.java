package defpackage;

import android.content.Context;
import android.view.View;
public final class s42 extends x86 {
    public final z32 r;

    public s42(z32 z32Var, Context context) {
        super(context);
        this.r = z32Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        d52 d52Var = (d52) this.r.V;
        return ep9.f(56.0f, d52Var.K.getPaddingTop() - d52Var.d.T.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

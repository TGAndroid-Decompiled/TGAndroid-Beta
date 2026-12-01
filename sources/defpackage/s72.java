package defpackage;

import android.content.Context;
import android.view.View;
public final class s72 extends c86 {
    public final l32 r;

    public s72(l32 l32Var, Context context) {
        super(context);
        this.r = l32Var;
    }

    @Override
    public final int k(int i, View view) {
        int i2;
        b82 b82Var = (b82) this.r.V;
        if (b82Var.h1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (b82Var.h1) {
            k += gl.M(160.0f);
        }
        if (!b82Var.h1) {
            k = mm9.f(7.0f, b82Var.d1 - b82Var.d.T.c, k);
        }
        if (b82Var.h1 && k == 0 && (i2 = b82Var.i1) >= 0) {
            b82Var.y0(i2);
            b82Var.i1 = -1;
        }
        b82Var.h1 = false;
        return k;
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

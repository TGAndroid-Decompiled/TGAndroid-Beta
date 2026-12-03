package defpackage;

import android.content.Context;
import android.view.View;
public final class g82 extends x86 {
    public final z32 r;

    public g82(z32 z32Var, Context context) {
        super(context);
        this.r = z32Var;
    }

    @Override
    public final int k(int i, View view) {
        int i2;
        p82 p82Var = (p82) this.r.V;
        if (p82Var.h1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (p82Var.h1) {
            k += pl.M(160.0f);
        }
        if (!p82Var.h1) {
            k = ep9.f(7.0f, p82Var.d1 - p82Var.d.T.c, k);
        }
        if (p82Var.h1 && k == 0 && (i2 = p82Var.i1) >= 0) {
            p82Var.y0(i2);
            p82Var.i1 = -1;
        }
        p82Var.h1 = false;
        return k;
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

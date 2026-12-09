package defpackage;

import android.content.Context;
import android.view.View;
public final class o82 extends sa6 {
    public final h42 r;

    public o82(h42 h42Var, Context context) {
        super(context);
        this.r = h42Var;
    }

    @Override
    public final int k(int i, View view) {
        int i2;
        x82 x82Var = (x82) this.r.V;
        if (x82Var.h1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (x82Var.h1) {
            k += bm.M(160.0f);
        }
        if (!x82Var.h1) {
            k = op9.f(7.0f, x82Var.d1 - x82Var.d.T.c, k);
        }
        if (x82Var.h1 && k == 0 && (i2 = x82Var.i1) >= 0) {
            x82Var.y0(i2);
            x82Var.i1 = -1;
        }
        x82Var.h1 = false;
        return k;
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

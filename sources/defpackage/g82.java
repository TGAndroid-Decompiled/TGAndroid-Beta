package defpackage;

import android.content.Context;
import android.view.View;
public final class g82 extends dc6 {
    public final x32 r;

    public g82(x32 x32Var, Context context) {
        super(context);
        this.r = x32Var;
    }

    @Override
    public final int k(int i, View view) {
        int i2;
        q82 q82Var = (q82) this.r.V;
        if (q82Var.h1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (q82Var.h1) {
            k += bm.M(160.0f);
        }
        if (!q82Var.h1) {
            k = nu9.f(7.0f, q82Var.d1 - q82Var.d.T.c, k);
        }
        if (q82Var.h1 && k == 0 && (i2 = q82Var.i1) >= 0) {
            q82Var.z0(i2);
            q82Var.i1 = -1;
        }
        q82Var.h1 = false;
        return k;
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

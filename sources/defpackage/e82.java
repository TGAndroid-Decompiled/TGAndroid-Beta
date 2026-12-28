package defpackage;

import android.content.Context;
import android.view.View;
public final class e82 extends ub6 {
    public final x32 r;

    public e82(x32 x32Var, Context context) {
        super(context);
        this.r = x32Var;
    }

    @Override
    public final int k(int i, View view) {
        int i2;
        o82 o82Var = (o82) this.r.V;
        if (o82Var.k1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (o82Var.k1) {
            k += nm.M(160.0f);
        }
        if (!o82Var.k1) {
            k = g59.f(7.0f, o82Var.g1 - o82Var.d.W.c, k);
        }
        if (o82Var.k1 && k == 0 && (i2 = o82Var.l1) >= 0) {
            o82Var.z0(i2);
            o82Var.l1 = -1;
        }
        o82Var.k1 = false;
        return k;
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

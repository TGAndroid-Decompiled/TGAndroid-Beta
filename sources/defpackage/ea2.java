package defpackage;

import android.content.Context;
import android.view.View;
public final class ea2 extends yh6 {
    public final v52 r;

    public ea2(v52 v52Var, Context context) {
        super(context);
        this.r = v52Var;
    }

    @Override
    public final int k(int i, View view) {
        int i2;
        oa2 oa2Var = (oa2) this.r.V;
        if (oa2Var.k1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (oa2Var.k1) {
            k += an.M(160.0f);
        }
        if (!oa2Var.k1) {
            k = de9.f(7.0f, oa2Var.g1 - oa2Var.d.W.c, k);
        }
        if (oa2Var.k1 && k == 0 && (i2 = oa2Var.l1) >= 0) {
            oa2Var.z0(i2);
            oa2Var.l1 = -1;
        }
        oa2Var.k1 = false;
        return k;
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

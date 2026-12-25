package defpackage;

import android.content.Context;
import android.view.View;
public final class ja2 extends ci6 {
    public final a62 r;

    public ja2(a62 a62Var, Context context) {
        super(context);
        this.r = a62Var;
    }

    @Override
    public final int k(int i, View view) {
        int i2;
        ta2 ta2Var = (ta2) this.r.V;
        if (ta2Var.k1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (ta2Var.k1) {
            k += cn.M(160.0f);
        }
        if (!ta2Var.k1) {
            k = hd9.f(7.0f, ta2Var.g1 - ta2Var.d.W.c, k);
        }
        if (ta2Var.k1 && k == 0 && (i2 = ta2Var.l1) >= 0) {
            ta2Var.z0(i2);
            ta2Var.l1 = -1;
        }
        ta2Var.k1 = false;
        return k;
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}

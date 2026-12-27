package defpackage;

import android.view.View;
public final class op0 implements ve, s78, ba5 {
    public final d01 a;

    public op0(d01 d01Var) {
        this.a = d01Var;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        return this.a.V(w9fVar);
    }

    @Override
    public final int c() {
        return ord.u0(ord.b5, this.a.K0);
    }

    @Override
    public final void o(df dfVar, int i) {
        this.a.dismiss();
        b85.c1(false, null);
    }
}

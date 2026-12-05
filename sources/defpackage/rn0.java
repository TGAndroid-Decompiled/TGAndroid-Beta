package defpackage;

import android.view.View;
public final class rn0 implements nd, ux7, k25 {
    public final ly0 a;

    public rn0(ly0 ly0Var) {
        this.a = ly0Var;
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        return this.a.V(tadVar);
    }

    @Override
    public final int g() {
        return lvb.v0(lvb.h5, this.a.H0);
    }

    @Override
    public final void n(qd qdVar, int i) {
        this.a.dismiss();
        t05.a1(false, null);
    }
}

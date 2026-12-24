package defpackage;

import android.view.View;
public final class sp0 implements we, x78, ha5 {
    public final i01 a;

    public sp0(i01 i01Var) {
        this.a = i01Var;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        return this.a.V(rqdVar);
    }

    @Override
    public final int i() {
        return l8c.u0(l8c.b5, this.a.K0);
    }

    @Override
    public final void y(ef efVar, int i) {
        this.a.dismiss();
        g85.c1(false, null);
    }
}

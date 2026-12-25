package defpackage;

import android.view.View;
public final class rp0 implements we, a78, fa5 {
    public final h01 a;

    public rp0(h01 h01Var) {
        this.a = h01Var;
    }

    @Override
    public final int i() {
        return d7c.u0(d7c.b5, this.a.K0);
    }

    @Override
    public final void y(ef efVar, int i) {
        this.a.dismiss();
        e85.c1(false, null);
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        return this.a.V(ipdVar);
    }
}

package defpackage;

import android.view.View;
public final class bo0 implements vd, gz7, v35 {
    public final vy0 a;

    public bo0(vy0 vy0Var) {
        this.a = vy0Var;
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        return this.a.V(sbdVar);
    }

    @Override
    public final int g() {
        return nwb.w0(nwb.h5, this.a.H0);
    }

    @Override
    public final void m(de deVar, int i) {
        this.a.dismiss();
        d25.a1(false, null);
    }
}

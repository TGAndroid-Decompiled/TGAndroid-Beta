package defpackage;

import android.view.View;
public final class so0 implements re, c08, z55 {
    public final dz0 a;

    public so0(dz0 dz0Var) {
        this.a = dz0Var;
    }

    @Override
    public final int k() {
        return aje.u0(aje.b5, this.a.K0);
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        return this.a.V(g0gVar);
    }

    @Override
    public final void u(ze zeVar, int i) {
        this.a.dismiss();
        z35.c1(false, null);
    }
}

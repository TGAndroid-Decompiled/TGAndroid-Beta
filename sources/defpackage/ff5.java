package defpackage;

import android.view.View;
public final class ff5 implements rs4, ed, uv7 {
    public final byte a;
    public final sf5 b;

    public ff5(sf5 sf5Var, byte b) {
        this.a = b;
        this.b = sf5Var;
    }

    @Override
    public final void a(int i) {
        sf5 sf5Var = this.b;
        sf5Var.b.a(Math.min(i, sf5Var.d0));
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        int i = gl.I0(e8dVar, false).d;
        sf5 sf5Var = this.b;
        sf5Var.n0 = i;
        o81 o81Var = sf5Var.G;
        if (o81Var != null) {
            o81Var.setPadding(0, 0, 0, i);
        }
        sf5Var.k0();
        sf5Var.i0();
        return e8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        sf5 sf5Var = this.b;
        switch (b) {
            case 1:
                sf5Var.r0();
                return;
            default:
                sf5Var.finishFragment();
                return;
        }
    }
}

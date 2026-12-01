package defpackage;

import android.view.View;
public final class gf5 implements View.OnClickListener {
    public final byte a;
    public final sf5 b;

    public gf5(sf5 sf5Var, byte b) {
        this.a = b;
        this.b = sf5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        sf5 sf5Var = this.b;
        switch (b) {
            case 0:
                sf5Var.Y = null;
                sf5Var.a0.b();
                sf5Var.h.b();
                sf5Var.l0();
                sf5Var.v0();
                sf5Var.w0();
                return;
            case 1:
                sf5Var.f.r.clearFocus();
                sf5Var.f.r.requestFocus();
                gl.F3(sf5Var.f.r);
                return;
            case 2:
                sf5Var.r0();
                return;
            case 3:
                sf5Var.q0(sf5Var.n0());
                return;
            default:
                sf5Var.q0(sf5Var.n0());
                return;
        }
    }
}

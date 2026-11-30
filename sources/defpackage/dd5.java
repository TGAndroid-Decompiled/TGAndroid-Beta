package defpackage;

import android.view.View;
public final class dd5 implements View.OnClickListener {
    public final byte a;
    public final pd5 b;

    public dd5(pd5 pd5Var, byte b) {
        this.a = b;
        this.b = pd5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        pd5 pd5Var = this.b;
        switch (b) {
            case 0:
                pd5Var.Y = null;
                pd5Var.a0.b();
                pd5Var.h.b();
                pd5Var.k0();
                pd5Var.u0();
                pd5Var.w0();
                return;
            case 1:
                pd5Var.f.r.clearFocus();
                pd5Var.f.r.requestFocus();
                gl.F3(pd5Var.f.r);
                return;
            case 2:
                pd5Var.q0();
                return;
            case 3:
                pd5Var.p0(pd5Var.m0());
                return;
            default:
                pd5Var.p0(pd5Var.m0());
                return;
        }
    }
}

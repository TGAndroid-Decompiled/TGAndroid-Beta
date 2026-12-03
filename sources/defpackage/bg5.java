package defpackage;

import android.view.View;
public final class bg5 implements View.OnClickListener {
    public final byte a;
    public final ng5 b;

    public bg5(ng5 ng5Var, byte b) {
        this.a = b;
        this.b = ng5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ng5 ng5Var = this.b;
        switch (b) {
            case 0:
                ng5Var.Y = null;
                ng5Var.a0.b();
                ng5Var.h.b();
                ng5Var.m0();
                ng5Var.w0();
                ng5Var.x0();
                return;
            case 1:
                ng5Var.f.r.clearFocus();
                ng5Var.f.r.requestFocus();
                pl.G3(ng5Var.f.r);
                return;
            case 2:
                ng5Var.s0();
                return;
            case 3:
                ng5Var.r0(ng5Var.o0());
                return;
            default:
                ng5Var.r0(ng5Var.o0());
                return;
        }
    }
}

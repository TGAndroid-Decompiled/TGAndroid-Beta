package defpackage;

import android.view.View;
public final class ff5 implements View.OnClickListener {
    public final byte a;
    public final rf5 b;

    public ff5(rf5 rf5Var, byte b) {
        this.a = b;
        this.b = rf5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rf5 rf5Var = this.b;
        switch (b) {
            case 0:
                rf5Var.Y = null;
                rf5Var.a0.b();
                rf5Var.h.b();
                rf5Var.m0();
                rf5Var.w0();
                rf5Var.x0();
                return;
            case 1:
                rf5Var.f.r.clearFocus();
                rf5Var.f.r.requestFocus();
                gl.F3(rf5Var.f.r);
                return;
            case 2:
                rf5Var.s0();
                return;
            case 3:
                rf5Var.r0(rf5Var.o0());
                return;
            default:
                rf5Var.r0(rf5Var.o0());
                return;
        }
    }
}

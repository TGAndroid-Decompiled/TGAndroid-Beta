package defpackage;

import android.view.View;
public final class ig5 implements View.OnClickListener {
    public final byte a;
    public final ug5 b;

    public ig5(ug5 ug5Var, byte b) {
        this.a = b;
        this.b = ug5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ug5 ug5Var = this.b;
        switch (b) {
            case 0:
                ug5Var.Y = null;
                ug5Var.a0.b();
                ug5Var.h.b();
                ug5Var.m0();
                ug5Var.w0();
                ug5Var.x0();
                return;
            case 1:
                ug5Var.f.r.clearFocus();
                ug5Var.f.r.requestFocus();
                pl.G3(ug5Var.f.r);
                return;
            case 2:
                ug5Var.s0();
                return;
            case 3:
                ug5Var.r0(ug5Var.o0());
                return;
            default:
                ug5Var.r0(ug5Var.o0());
                return;
        }
    }
}

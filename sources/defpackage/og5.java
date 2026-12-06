package defpackage;

import android.view.View;
public final class og5 implements View.OnClickListener {
    public final byte a;
    public final ah5 b;

    public og5(ah5 ah5Var, byte b) {
        this.a = b;
        this.b = ah5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ah5 ah5Var = this.b;
        switch (b) {
            case 0:
                ah5Var.Y = null;
                ah5Var.a0.b();
                ah5Var.h.b();
                ah5Var.m0();
                ah5Var.w0();
                ah5Var.x0();
                return;
            case 1:
                ah5Var.f.r.clearFocus();
                ah5Var.f.r.requestFocus();
                ul.G3(ah5Var.f.r);
                return;
            case 2:
                ah5Var.s0();
                return;
            case 3:
                ah5Var.r0(ah5Var.o0());
                return;
            default:
                ah5Var.r0(ah5Var.o0());
                return;
        }
    }
}

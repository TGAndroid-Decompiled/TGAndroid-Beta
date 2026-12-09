package defpackage;

import android.view.View;
public final class sh5 implements View.OnClickListener {
    public final byte a;
    public final ei5 b;

    public sh5(ei5 ei5Var, byte b) {
        this.a = b;
        this.b = ei5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ei5 ei5Var = this.b;
        switch (b) {
            case 0:
                ei5Var.Y = null;
                ei5Var.a0.b();
                ei5Var.h.b();
                ei5Var.m0();
                ei5Var.w0();
                ei5Var.x0();
                return;
            case 1:
                ei5Var.f.r.clearFocus();
                ei5Var.f.r.requestFocus();
                bm.H3(ei5Var.f.r);
                return;
            case 2:
                ei5Var.s0();
                return;
            case 3:
                ei5Var.r0(ei5Var.o0());
                return;
            default:
                ei5Var.r0(ei5Var.o0());
                return;
        }
    }
}

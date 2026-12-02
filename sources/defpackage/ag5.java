package defpackage;

import android.view.View;
public final class ag5 implements View.OnClickListener {
    public final byte a;
    public final mg5 b;

    public ag5(mg5 mg5Var, byte b) {
        this.a = b;
        this.b = mg5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        mg5 mg5Var = this.b;
        switch (b) {
            case 0:
                mg5Var.Y = null;
                mg5Var.a0.b();
                mg5Var.h.b();
                mg5Var.m0();
                mg5Var.w0();
                mg5Var.x0();
                return;
            case 1:
                mg5Var.f.r.clearFocus();
                mg5Var.f.r.requestFocus();
                ol.F3(mg5Var.f.r);
                return;
            case 2:
                mg5Var.s0();
                return;
            case 3:
                mg5Var.r0(mg5Var.o0());
                return;
            default:
                mg5Var.r0(mg5Var.o0());
                return;
        }
    }
}

package defpackage;

import android.view.View;
public final class he5 implements View.OnClickListener {
    public final byte a;
    public final te5 b;

    public he5(te5 te5Var, byte b) {
        this.a = b;
        this.b = te5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        te5 te5Var = this.b;
        switch (b) {
            case 0:
                te5Var.Y = null;
                te5Var.a0.b();
                te5Var.h.b();
                te5Var.l0();
                te5Var.v0();
                te5Var.w0();
                return;
            case 1:
                te5Var.f.r.clearFocus();
                te5Var.f.r.requestFocus();
                hl.F3(te5Var.f.r);
                return;
            case 2:
                te5Var.r0();
                return;
            case 3:
                te5Var.q0(te5Var.n0());
                return;
            default:
                te5Var.q0(te5Var.n0());
                return;
        }
    }
}

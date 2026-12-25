package defpackage;

import android.view.View;
public final class oo5 implements View.OnClickListener {
    public final byte a;
    public final ap5 b;

    public oo5(ap5 ap5Var, byte b) {
        this.a = b;
        this.b = ap5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ap5 ap5Var = this.b;
        switch (b) {
            case 0:
                ap5Var.b0 = null;
                ap5Var.d0.b();
                ap5Var.h.b();
                ap5Var.t0();
                ap5Var.E0();
                ap5Var.F0();
                return;
            case 1:
                ap5Var.f.r.clearFocus();
                ap5Var.f.r.requestFocus();
                cn.I3(ap5Var.f.r);
                return;
            case 2:
                ap5Var.A0();
                return;
            case 3:
                ap5Var.z0(ap5Var.w0());
                return;
            default:
                ap5Var.z0(ap5Var.w0());
                return;
        }
    }
}

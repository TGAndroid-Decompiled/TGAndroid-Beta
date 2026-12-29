package defpackage;

import android.view.View;
public final class aj5 implements View.OnClickListener {
    public final byte a;
    public final lj5 b;

    public aj5(lj5 lj5Var, byte b) {
        this.a = b;
        this.b = lj5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        lj5 lj5Var = this.b;
        switch (b) {
            case 0:
                lj5Var.b0 = null;
                lj5Var.d0.b();
                lj5Var.h.b();
                lj5Var.u0();
                lj5Var.E0();
                lj5Var.F0();
                return;
            case 1:
                lj5Var.f.r.clearFocus();
                lj5Var.f.r.requestFocus();
                nm.J3(lj5Var.f.r);
                return;
            case 2:
                lj5Var.A0();
                return;
            case 3:
                lj5Var.z0(lj5Var.w0());
                return;
            default:
                lj5Var.z0(lj5Var.w0());
                return;
        }
    }
}

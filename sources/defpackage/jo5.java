package defpackage;

import android.view.View;
public final class jo5 implements View.OnClickListener {
    public final byte a;
    public final vo5 b;

    public jo5(vo5 vo5Var, byte b) {
        this.a = b;
        this.b = vo5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        vo5 vo5Var = this.b;
        switch (b) {
            case 0:
                vo5Var.b0 = null;
                vo5Var.d0.b();
                vo5Var.h.b();
                vo5Var.u0();
                vo5Var.E0();
                vo5Var.F0();
                return;
            case 1:
                vo5Var.f.r.clearFocus();
                vo5Var.f.r.requestFocus();
                an.J3(vo5Var.f.r);
                return;
            case 2:
                vo5Var.A0();
                return;
            case 3:
                vo5Var.z0(vo5Var.w0());
                return;
            default:
                vo5Var.z0(vo5Var.w0());
                return;
        }
    }
}

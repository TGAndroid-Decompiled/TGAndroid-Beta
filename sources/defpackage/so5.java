package defpackage;

import android.view.View;
public final class so5 implements View.OnClickListener {
    public final byte a;
    public final ep5 b;

    public so5(ep5 ep5Var, byte b) {
        this.a = b;
        this.b = ep5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ep5 ep5Var = this.b;
        switch (b) {
            case 0:
                ep5Var.b0 = null;
                ep5Var.d0.b();
                ep5Var.h.b();
                ep5Var.t0();
                ep5Var.E0();
                ep5Var.F0();
                return;
            case 1:
                ep5Var.f.r.clearFocus();
                ep5Var.f.r.requestFocus();
                cn.I3(ep5Var.f.r);
                return;
            case 2:
                ep5Var.A0();
                return;
            case 3:
                ep5Var.z0(ep5Var.w0());
                return;
            default:
                ep5Var.z0(ep5Var.w0());
                return;
        }
    }
}

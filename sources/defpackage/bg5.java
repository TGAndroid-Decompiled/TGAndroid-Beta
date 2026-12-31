package defpackage;

import android.view.View;
public final class bg5 implements View.OnClickListener {
    public final byte a;
    public final mg5 b;

    public bg5(mg5 mg5Var, byte b) {
        this.a = b;
        this.b = mg5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        mg5 mg5Var = this.b;
        switch (b) {
            case 0:
                mg5Var.b0 = null;
                mg5Var.d0.b();
                mg5Var.h.b();
                mg5Var.t0();
                mg5Var.D0();
                mg5Var.E0();
                return;
            case 1:
                mg5Var.f.r.clearFocus();
                mg5Var.f.r.requestFocus();
                pm.J3(mg5Var.f.r);
                return;
            case 2:
                mg5Var.z0();
                return;
            case 3:
                mg5Var.y0(mg5Var.v0());
                return;
            default:
                mg5Var.y0(mg5Var.v0());
                return;
        }
    }
}

package defpackage;

import android.view.ViewGroup;
public final class fy2 extends n8 {
    public final ky2 p;

    public fy2(ky2 ky2Var, ViewGroup viewGroup) {
        super(viewGroup, -2, -2);
        this.p = ky2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        oy2 oy2Var = this.p.a;
        oy2Var.k = null;
        oy2Var.K = false;
        if (oy2Var.R) {
            oy2Var.b();
        }
    }
}

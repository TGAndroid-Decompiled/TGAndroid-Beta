package defpackage;

import android.view.ViewGroup;
public final class fy2 extends m8 {
    public final ky2 o;

    public fy2(ky2 ky2Var, ViewGroup viewGroup) {
        super(viewGroup, -2, -2);
        this.o = ky2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        oy2 oy2Var = this.o.a;
        oy2Var.k = null;
        oy2Var.K = false;
        if (oy2Var.R) {
            oy2Var.b();
        }
    }
}

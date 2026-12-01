package defpackage;

import android.view.ViewGroup;
public final class mx2 extends m8 {
    public final rx2 o;

    public mx2(rx2 rx2Var, ViewGroup viewGroup) {
        super(viewGroup, -2, -2);
        this.o = rx2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        vx2 vx2Var = this.o.a;
        vx2Var.k = null;
        vx2Var.K = false;
        if (vx2Var.R) {
            vx2Var.b();
        }
    }
}

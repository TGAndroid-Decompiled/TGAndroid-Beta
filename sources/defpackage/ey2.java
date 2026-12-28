package defpackage;

import android.view.ViewGroup;
public final class ey2 extends m8 {
    public final jy2 p;

    public ey2(jy2 jy2Var, ViewGroup viewGroup) {
        super(viewGroup, -2, -2);
        this.p = jy2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        my2 my2Var = this.p.a;
        my2Var.k = null;
        my2Var.K = false;
        if (my2Var.R) {
            my2Var.b();
        }
    }
}

package defpackage;

import android.view.ViewGroup;
public final class ky2 extends o8 {
    public final py2 p;

    public ky2(py2 py2Var, ViewGroup viewGroup) {
        super(viewGroup, -2, -2);
        this.p = py2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        ty2 ty2Var = this.p.a;
        ty2Var.k = null;
        ty2Var.K = false;
        if (ty2Var.R) {
            ty2Var.b();
        }
    }
}

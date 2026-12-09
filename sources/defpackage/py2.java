package defpackage;

import android.view.ViewGroup;
public final class py2 extends o8 {
    public final uy2 p;

    public py2(uy2 uy2Var, ViewGroup viewGroup) {
        super(viewGroup, -2, -2);
        this.p = uy2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        yy2 yy2Var = this.p.a;
        yy2Var.k = null;
        yy2Var.K = false;
        if (yy2Var.R) {
            yy2Var.b();
        }
    }
}

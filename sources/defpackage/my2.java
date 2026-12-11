package defpackage;

import android.view.ViewGroup;
public final class my2 extends o8 {
    public final ry2 p;

    public my2(ry2 ry2Var, ViewGroup viewGroup) {
        super(viewGroup, -2, -2);
        this.p = ry2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        vy2 vy2Var = this.p.a;
        vy2Var.k = null;
        vy2Var.K = false;
        if (vy2Var.R) {
            vy2Var.b();
        }
    }
}

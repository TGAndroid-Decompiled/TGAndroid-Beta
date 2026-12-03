package defpackage;

import android.view.ViewGroup;
public final class gy2 extends m8 {
    public final ly2 o;

    public gy2(ly2 ly2Var, ViewGroup viewGroup) {
        super(viewGroup, -2, -2);
        this.o = ly2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        py2 py2Var = this.o.a;
        py2Var.k = null;
        py2Var.K = false;
        if (py2Var.R) {
            py2Var.b();
        }
    }
}

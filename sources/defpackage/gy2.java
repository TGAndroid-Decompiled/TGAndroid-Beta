package defpackage;

import android.view.ViewGroup;
public final class gy2 extends m8 {
    public final ly2 p;

    public gy2(ly2 ly2Var, ViewGroup viewGroup) {
        super(viewGroup, -2, -2);
        this.p = ly2Var;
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

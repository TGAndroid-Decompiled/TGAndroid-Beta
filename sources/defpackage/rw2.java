package defpackage;

import android.view.ViewGroup;
public final class rw2 extends m8 {
    public final ww2 o;

    public rw2(ww2 ww2Var, ViewGroup viewGroup) {
        super(viewGroup, -2, -2);
        this.o = ww2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        ax2 ax2Var = this.o.a;
        ax2Var.k = null;
        ax2Var.K = false;
        if (ax2Var.R) {
            ax2Var.b();
        }
    }
}

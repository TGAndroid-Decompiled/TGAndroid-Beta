package defpackage;

import android.view.ViewGroup;
public final class rw2 extends o8 {
    public final ww2 p;

    public rw2(ww2 ww2Var, ViewGroup viewGroup) {
        super(viewGroup, -2, -2);
        this.p = ww2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        zw2 zw2Var = this.p.a;
        zw2Var.k = null;
        zw2Var.K = false;
        if (zw2Var.R) {
            zw2Var.b();
        }
    }
}

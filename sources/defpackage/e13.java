package defpackage;

import android.view.ViewGroup;
public final class e13 extends o8 {
    public final j13 p;

    public e13(j13 j13Var, ViewGroup viewGroup) {
        super(viewGroup, -2, -2);
        this.p = j13Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        n13 n13Var = this.p.a;
        n13Var.k = null;
        n13Var.K = false;
        if (n13Var.R) {
            n13Var.b();
        }
    }
}

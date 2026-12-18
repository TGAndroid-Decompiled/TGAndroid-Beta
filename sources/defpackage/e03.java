package defpackage;

import android.view.ViewGroup;
public final class e03 extends o8 {
    public final j03 p;

    public e03(j03 j03Var, ViewGroup viewGroup) {
        super(viewGroup, -2, -2);
        this.p = j03Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        n03 n03Var = this.p.a;
        n03Var.k = null;
        n03Var.K = false;
        if (n03Var.R) {
            n03Var.b();
        }
    }
}

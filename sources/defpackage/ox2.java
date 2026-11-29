package defpackage;

import android.view.ViewGroup;
public final class ox2 extends m8 {
    public final tx2 o;

    public ox2(tx2 tx2Var, ViewGroup viewGroup) {
        super(viewGroup, -2, -2);
        this.o = tx2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        xx2 xx2Var = this.o.a;
        xx2Var.k = null;
        xx2Var.K = false;
        if (xx2Var.R) {
            xx2Var.b();
        }
    }
}

package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class bx5 extends m8 {
    public final ViewGroup o;
    public final hx5 p;

    public bx5(hx5 hx5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.p = hx5Var;
        this.o = viewGroup;
    }

    @Override
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.o;
        hx5 hx5Var = this.p;
        hx5Var.w(viewGroup);
        Runnable runnable = hx5Var.p;
        if (runnable != null) {
            runnable.run();
            hx5Var.p = null;
        }
    }
}

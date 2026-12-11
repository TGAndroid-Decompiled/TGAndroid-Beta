package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class nz5 extends o8 {
    public final ViewGroup p;
    public final uz5 q;

    public nz5(uz5 uz5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = uz5Var;
        this.p = viewGroup;
    }

    @Override
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        uz5 uz5Var = this.q;
        uz5Var.w(viewGroup);
        Runnable runnable = uz5Var.p;
        if (runnable != null) {
            runnable.run();
            uz5Var.p = null;
        }
    }
}

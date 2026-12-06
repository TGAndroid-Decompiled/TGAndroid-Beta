package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class ly5 extends o8 {
    public final ViewGroup p;
    public final sy5 q;

    public ly5(sy5 sy5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = sy5Var;
        this.p = viewGroup;
    }

    @Override
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        sy5 sy5Var = this.q;
        sy5Var.w(viewGroup);
        Runnable runnable = sy5Var.p;
        if (runnable != null) {
            runnable.run();
            sy5Var.p = null;
        }
    }
}

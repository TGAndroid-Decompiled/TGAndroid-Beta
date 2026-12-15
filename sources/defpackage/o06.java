package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class o06 extends o8 {
    public final ViewGroup p;
    public final v06 q;

    public o06(v06 v06Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = v06Var;
        this.p = viewGroup;
    }

    @Override
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        v06 v06Var = this.q;
        v06Var.w(viewGroup);
        Runnable runnable = v06Var.p;
        if (runnable != null) {
            runnable.run();
            v06Var.p = null;
        }
    }
}

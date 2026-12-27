package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class r66 extends o8 {
    public final ViewGroup p;
    public final y66 q;

    public r66(y66 y66Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = y66Var;
        this.p = viewGroup;
    }

    @Override
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        y66 y66Var = this.q;
        y66Var.w(viewGroup);
        Runnable runnable = y66Var.p;
        if (runnable != null) {
            runnable.run();
            y66Var.p = null;
        }
    }
}

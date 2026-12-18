package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class r56 extends o8 {
    public final ViewGroup p;
    public final y56 q;

    public r56(y56 y56Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = y56Var;
        this.p = viewGroup;
    }

    @Override
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        y56 y56Var = this.q;
        y56Var.w(viewGroup);
        Runnable runnable = y56Var.p;
        if (runnable != null) {
            runnable.run();
            y56Var.p = null;
        }
    }
}

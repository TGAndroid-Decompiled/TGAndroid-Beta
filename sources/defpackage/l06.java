package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class l06 extends o8 {
    public final ViewGroup p;
    public final s06 q;

    public l06(s06 s06Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = s06Var;
        this.p = viewGroup;
    }

    @Override
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        s06 s06Var = this.q;
        s06Var.w(viewGroup);
        Runnable runnable = s06Var.p;
        if (runnable != null) {
            runnable.run();
            s06Var.p = null;
        }
    }
}

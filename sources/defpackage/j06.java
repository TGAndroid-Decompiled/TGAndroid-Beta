package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class j06 extends o8 {
    public final ViewGroup p;
    public final q06 q;

    public j06(q06 q06Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = q06Var;
        this.p = viewGroup;
    }

    @Override
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        q06 q06Var = this.q;
        q06Var.w(viewGroup);
        Runnable runnable = q06Var.p;
        if (runnable != null) {
            runnable.run();
            q06Var.p = null;
        }
    }
}

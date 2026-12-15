package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class m06 extends o8 {
    public final ViewGroup p;
    public final t06 q;

    public m06(t06 t06Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = t06Var;
        this.p = viewGroup;
    }

    @Override
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        t06 t06Var = this.q;
        t06Var.w(viewGroup);
        Runnable runnable = t06Var.p;
        if (runnable != null) {
            runnable.run();
            t06Var.p = null;
        }
    }
}

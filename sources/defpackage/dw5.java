package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class dw5 extends m8 {
    public final ViewGroup o;
    public final jw5 p;

    public dw5(jw5 jw5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.p = jw5Var;
        this.o = viewGroup;
    }

    @Override
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.o;
        jw5 jw5Var = this.p;
        jw5Var.w(viewGroup);
        Runnable runnable = jw5Var.p;
        if (runnable != null) {
            runnable.run();
            jw5Var.p = null;
        }
    }
}

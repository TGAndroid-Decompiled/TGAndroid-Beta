package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class cx5 extends m8 {
    public final ViewGroup o;
    public final ix5 p;

    public cx5(ix5 ix5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.p = ix5Var;
        this.o = viewGroup;
    }

    @Override
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.o;
        ix5 ix5Var = this.p;
        ix5Var.w(viewGroup);
        Runnable runnable = ix5Var.p;
        if (runnable != null) {
            runnable.run();
            ix5Var.p = null;
        }
    }
}

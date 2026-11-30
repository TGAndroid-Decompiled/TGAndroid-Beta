package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class av5 extends m8 {
    public final ViewGroup o;
    public final gv5 p;

    public av5(gv5 gv5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.p = gv5Var;
        this.o = viewGroup;
    }

    @Override
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.o;
        gv5 gv5Var = this.p;
        gv5Var.w(viewGroup);
        Runnable runnable = gv5Var.p;
        if (runnable != null) {
            runnable.run();
            gv5Var.p = null;
        }
    }
}

package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class a16 extends m8 {
    public final ViewGroup p;
    public final h16 q;

    public a16(h16 h16Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = h16Var;
        this.p = viewGroup;
    }

    @Override
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        h16 h16Var = this.q;
        h16Var.w(viewGroup);
        Runnable runnable = h16Var.p;
        if (runnable != null) {
            runnable.run();
            h16Var.p = null;
        }
    }
}

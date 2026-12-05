package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class gy5 extends n8 {
    public final ViewGroup p;
    public final ny5 q;

    public gy5(ny5 ny5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = ny5Var;
        this.p = viewGroup;
    }

    @Override
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        ny5 ny5Var = this.q;
        ny5Var.w(viewGroup);
        Runnable runnable = ny5Var.p;
        if (runnable != null) {
            runnable.run();
            ny5Var.p = null;
        }
    }
}

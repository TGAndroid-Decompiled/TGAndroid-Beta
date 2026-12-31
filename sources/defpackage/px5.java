package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class px5 extends o8 {
    public final ViewGroup p;
    public final wx5 q;

    public px5(wx5 wx5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = wx5Var;
        this.p = viewGroup;
    }

    @Override
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        wx5 wx5Var = this.q;
        wx5Var.w(viewGroup);
        Runnable runnable = wx5Var.p;
        if (runnable != null) {
            runnable.run();
            wx5Var.p = null;
        }
    }
}

package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class pz5 extends o8 {
    public final ViewGroup p;
    public final wz5 q;

    public pz5(wz5 wz5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = wz5Var;
        this.p = viewGroup;
    }

    @Override
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        wz5 wz5Var = this.q;
        wz5Var.w(viewGroup);
        Runnable runnable = wz5Var.p;
        if (runnable != null) {
            runnable.run();
            wz5Var.p = null;
        }
    }
}

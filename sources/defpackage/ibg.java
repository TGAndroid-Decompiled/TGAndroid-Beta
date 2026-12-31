package defpackage;

import android.view.WindowInsets;
public class ibg extends hbg {
    public ut5 n;

    public ibg(qbg qbgVar, WindowInsets windowInsets) {
        super(qbgVar, windowInsets);
        this.n = null;
    }

    @Override
    public qbg b() {
        return qbg.h(null, this.c.consumeStableInsets());
    }

    @Override
    public qbg c() {
        return qbg.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final ut5 i() {
        ut5 ut5Var = this.n;
        if (ut5Var == null) {
            WindowInsets windowInsets = this.c;
            ut5 b = ut5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return ut5Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(ut5 ut5Var) {
        this.n = ut5Var;
    }
}

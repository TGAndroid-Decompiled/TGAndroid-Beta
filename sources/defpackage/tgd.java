package defpackage;

import android.view.WindowInsets;
public class tgd extends sgd {
    public hx5 n;

    public tgd(bhd bhdVar, WindowInsets windowInsets) {
        super(bhdVar, windowInsets);
        this.n = null;
    }

    @Override
    public bhd b() {
        return bhd.h(null, this.c.consumeStableInsets());
    }

    @Override
    public bhd c() {
        return bhd.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final hx5 i() {
        hx5 hx5Var = this.n;
        if (hx5Var == null) {
            WindowInsets windowInsets = this.c;
            hx5 b = hx5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return hx5Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(hx5 hx5Var) {
        this.n = hx5Var;
    }
}

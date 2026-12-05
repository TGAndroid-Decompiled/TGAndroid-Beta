package defpackage;

import android.view.WindowInsets;
public class lad extends kad {
    public nu5 n;

    public lad(tad tadVar, WindowInsets windowInsets) {
        super(tadVar, windowInsets);
        this.n = null;
    }

    @Override
    public tad b() {
        return tad.h(null, this.c.consumeStableInsets());
    }

    @Override
    public tad c() {
        return tad.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final nu5 i() {
        nu5 nu5Var = this.n;
        if (nu5Var == null) {
            WindowInsets windowInsets = this.c;
            nu5 b = nu5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return nu5Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(nu5 nu5Var) {
        this.n = nu5Var;
    }
}

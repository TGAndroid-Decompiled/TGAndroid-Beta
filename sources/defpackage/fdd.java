package defpackage;

import android.view.WindowInsets;
public class fdd extends edd {
    public uw5 n;

    public fdd(ndd nddVar, WindowInsets windowInsets) {
        super(nddVar, windowInsets);
        this.n = null;
    }

    @Override
    public ndd b() {
        return ndd.h(null, this.c.consumeStableInsets());
    }

    @Override
    public ndd c() {
        return ndd.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final uw5 i() {
        uw5 uw5Var = this.n;
        if (uw5Var == null) {
            WindowInsets windowInsets = this.c;
            uw5 b = uw5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return uw5Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(uw5 uw5Var) {
        this.n = uw5Var;
    }
}

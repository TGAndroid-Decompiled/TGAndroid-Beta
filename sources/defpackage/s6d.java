package defpackage;

import android.view.WindowInsets;
public class s6d extends r6d {
    public os5 n;

    public s6d(a7d a7dVar, WindowInsets windowInsets) {
        super(a7dVar, windowInsets);
        this.n = null;
    }

    @Override
    public a7d b() {
        return a7d.h(null, this.c.consumeStableInsets());
    }

    @Override
    public a7d c() {
        return a7d.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final os5 i() {
        os5 os5Var = this.n;
        if (os5Var == null) {
            WindowInsets windowInsets = this.c;
            os5 b = os5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return os5Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(os5 os5Var) {
        this.n = os5Var;
    }
}

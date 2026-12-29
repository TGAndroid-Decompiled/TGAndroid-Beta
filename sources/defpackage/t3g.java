package defpackage;

import android.view.WindowInsets;
public class t3g extends s3g {
    public ex5 n;

    public t3g(b4g b4gVar, WindowInsets windowInsets) {
        super(b4gVar, windowInsets);
        this.n = null;
    }

    @Override
    public b4g b() {
        return b4g.h(null, this.c.consumeStableInsets());
    }

    @Override
    public b4g c() {
        return b4g.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final ex5 i() {
        ex5 ex5Var = this.n;
        if (ex5Var == null) {
            WindowInsets windowInsets = this.c;
            ex5 b = ex5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return ex5Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(ex5 ex5Var) {
        this.n = ex5Var;
    }
}

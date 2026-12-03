package defpackage;

import android.view.WindowInsets;
public class v8d extends u8d {
    public eu5 n;

    public v8d(d9d d9dVar, WindowInsets windowInsets) {
        super(d9dVar, windowInsets);
        this.n = null;
    }

    @Override
    public d9d b() {
        return d9d.h(null, this.c.consumeStableInsets());
    }

    @Override
    public d9d c() {
        return d9d.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final eu5 i() {
        eu5 eu5Var = this.n;
        if (eu5Var == null) {
            WindowInsets windowInsets = this.c;
            eu5 b = eu5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return eu5Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(eu5 eu5Var) {
        this.n = eu5Var;
    }
}

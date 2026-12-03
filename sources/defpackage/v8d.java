package defpackage;

import android.view.WindowInsets;
public class v8d extends u8d {
    public gu5 n;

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
    public final gu5 i() {
        gu5 gu5Var = this.n;
        if (gu5Var == null) {
            WindowInsets windowInsets = this.c;
            gu5 b = gu5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return gu5Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(gu5 gu5Var) {
        this.n = gu5Var;
    }
}

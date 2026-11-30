package defpackage;

import android.view.WindowInsets;
public class a5d extends z4d {
    public lr5 n;

    public a5d(i5d i5dVar, WindowInsets windowInsets) {
        super(i5dVar, windowInsets);
        this.n = null;
    }

    @Override
    public i5d b() {
        return i5d.h(null, this.c.consumeStableInsets());
    }

    @Override
    public i5d c() {
        return i5d.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final lr5 i() {
        lr5 lr5Var = this.n;
        if (lr5Var == null) {
            WindowInsets windowInsets = this.c;
            lr5 b = lr5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return lr5Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(lr5 lr5Var) {
        this.n = lr5Var;
    }
}

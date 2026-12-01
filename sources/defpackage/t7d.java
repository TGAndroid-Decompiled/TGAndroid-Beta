package defpackage;

import android.view.WindowInsets;
public class t7d extends s7d {
    public kt5 n;

    public t7d(b8d b8dVar, WindowInsets windowInsets) {
        super(b8dVar, windowInsets);
        this.n = null;
    }

    @Override
    public b8d b() {
        return b8d.h(null, this.c.consumeStableInsets());
    }

    @Override
    public b8d c() {
        return b8d.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final kt5 i() {
        kt5 kt5Var = this.n;
        if (kt5Var == null) {
            WindowInsets windowInsets = this.c;
            kt5 b = kt5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return kt5Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(kt5 kt5Var) {
        this.n = kt5Var;
    }
}

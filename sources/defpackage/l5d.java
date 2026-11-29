package defpackage;

import android.view.WindowInsets;
public class l5d extends k5d {
    public gs5 n;

    public l5d(t5d t5dVar, WindowInsets windowInsets) {
        super(t5dVar, windowInsets);
        this.n = null;
    }

    @Override
    public t5d b() {
        return t5d.h(null, this.c.consumeStableInsets());
    }

    @Override
    public t5d c() {
        return t5d.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final gs5 i() {
        gs5 gs5Var = this.n;
        if (gs5Var == null) {
            WindowInsets windowInsets = this.c;
            gs5 b = gs5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return gs5Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(gs5 gs5Var) {
        this.n = gs5Var;
    }
}

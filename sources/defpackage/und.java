package defpackage;

import android.view.WindowInsets;
public class und extends tnd {
    public u16 n;

    public und(cod codVar, WindowInsets windowInsets) {
        super(codVar, windowInsets);
        this.n = null;
    }

    @Override
    public cod b() {
        return cod.h(null, this.c.consumeStableInsets());
    }

    @Override
    public cod c() {
        return cod.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final u16 i() {
        u16 u16Var = this.n;
        if (u16Var == null) {
            WindowInsets windowInsets = this.c;
            u16 b = u16.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return u16Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(u16 u16Var) {
        this.n = u16Var;
    }
}

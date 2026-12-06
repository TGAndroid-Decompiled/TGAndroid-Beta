package defpackage;

import android.view.WindowInsets;
public class rad extends qad {
    public uu5 n;

    public rad(zad zadVar, WindowInsets windowInsets) {
        super(zadVar, windowInsets);
        this.n = null;
    }

    @Override
    public zad b() {
        return zad.h(null, this.c.consumeStableInsets());
    }

    @Override
    public zad c() {
        return zad.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final uu5 i() {
        uu5 uu5Var = this.n;
        if (uu5Var == null) {
            WindowInsets windowInsets = this.c;
            uu5 b = uu5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return uu5Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(uu5 uu5Var) {
        this.n = uu5Var;
    }
}

package defpackage;

import android.view.WindowInsets;
public class hdd extends gdd {
    public vw5 n;

    public hdd(pdd pddVar, WindowInsets windowInsets) {
        super(pddVar, windowInsets);
        this.n = null;
    }

    @Override
    public pdd b() {
        return pdd.h(null, this.c.consumeStableInsets());
    }

    @Override
    public pdd c() {
        return pdd.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final vw5 i() {
        vw5 vw5Var = this.n;
        if (vw5Var == null) {
            WindowInsets windowInsets = this.c;
            vw5 b = vw5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return vw5Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(vw5 vw5Var) {
        this.n = vw5Var;
    }
}

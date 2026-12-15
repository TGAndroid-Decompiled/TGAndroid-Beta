package defpackage;

import android.view.WindowInsets;
public class jdd extends idd {
    public xw5 n;

    public jdd(rdd rddVar, WindowInsets windowInsets) {
        super(rddVar, windowInsets);
        this.n = null;
    }

    @Override
    public rdd b() {
        return rdd.h(null, this.c.consumeStableInsets());
    }

    @Override
    public rdd c() {
        return rdd.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final xw5 i() {
        xw5 xw5Var = this.n;
        if (xw5Var == null) {
            WindowInsets windowInsets = this.c;
            xw5 b = xw5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return xw5Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(xw5 xw5Var) {
        this.n = xw5Var;
    }
}

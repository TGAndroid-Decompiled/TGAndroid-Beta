package defpackage;

import android.view.WindowInsets;
public class kbd extends jbd {
    public yv5 n;

    public kbd(sbd sbdVar, WindowInsets windowInsets) {
        super(sbdVar, windowInsets);
        this.n = null;
    }

    @Override
    public sbd b() {
        return sbd.h(null, this.c.consumeStableInsets());
    }

    @Override
    public sbd c() {
        return sbd.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final yv5 i() {
        yv5 yv5Var = this.n;
        if (yv5Var == null) {
            WindowInsets windowInsets = this.c;
            yv5 b = yv5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return yv5Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(yv5 yv5Var) {
        this.n = yv5Var;
    }
}

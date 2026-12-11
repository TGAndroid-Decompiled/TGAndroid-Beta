package defpackage;

import android.view.WindowInsets;
public class cbd extends bbd {
    public xv5 n;

    public cbd(kbd kbdVar, WindowInsets windowInsets) {
        super(kbdVar, windowInsets);
        this.n = null;
    }

    @Override
    public kbd b() {
        return kbd.h(null, this.c.consumeStableInsets());
    }

    @Override
    public kbd c() {
        return kbd.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final xv5 i() {
        xv5 xv5Var = this.n;
        if (xv5Var == null) {
            WindowInsets windowInsets = this.c;
            xv5 b = xv5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return xv5Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(xv5 xv5Var) {
        this.n = xv5Var;
    }
}

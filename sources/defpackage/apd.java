package defpackage;

import android.view.WindowInsets;
public class apd extends zod {
    public x26 n;

    public apd(ipd ipdVar, WindowInsets windowInsets) {
        super(ipdVar, windowInsets);
        this.n = null;
    }

    @Override
    public ipd b() {
        return ipd.h(null, this.c.consumeStableInsets());
    }

    @Override
    public ipd c() {
        return ipd.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final x26 i() {
        x26 x26Var = this.n;
        if (x26Var == null) {
            WindowInsets windowInsets = this.c;
            x26 b = x26.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return x26Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(x26 x26Var) {
        this.n = x26Var;
    }
}

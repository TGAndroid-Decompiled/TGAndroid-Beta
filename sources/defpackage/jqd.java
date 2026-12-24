package defpackage;

import android.view.WindowInsets;
public class jqd extends iqd {
    public b36 n;

    public jqd(rqd rqdVar, WindowInsets windowInsets) {
        super(rqdVar, windowInsets);
        this.n = null;
    }

    @Override
    public rqd b() {
        return rqd.h(null, this.c.consumeStableInsets());
    }

    @Override
    public rqd c() {
        return rqd.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final b36 i() {
        b36 b36Var = this.n;
        if (b36Var == null) {
            WindowInsets windowInsets = this.c;
            b36 b = b36.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return b36Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(b36 b36Var) {
        this.n = b36Var;
    }
}

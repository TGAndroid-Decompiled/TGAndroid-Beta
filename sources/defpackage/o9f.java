package defpackage;

import android.view.WindowInsets;
public class o9f extends n9f {
    public t26 n;

    public o9f(w9f w9fVar, WindowInsets windowInsets) {
        super(w9fVar, windowInsets);
        this.n = null;
    }

    @Override
    public w9f b() {
        return w9f.h(null, this.c.consumeStableInsets());
    }

    @Override
    public w9f c() {
        return w9f.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final t26 i() {
        t26 t26Var = this.n;
        if (t26Var == null) {
            WindowInsets windowInsets = this.c;
            t26 b = t26.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return t26Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(t26 t26Var) {
        this.n = t26Var;
    }
}

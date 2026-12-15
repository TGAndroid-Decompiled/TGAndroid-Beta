package defpackage;

import android.view.WindowInsets;
public final class add extends zcd {
    public static final edd s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = edd.h(null, windowInsets);
    }

    public add(edd eddVar, WindowInsets windowInsets) {
        super(eddVar, windowInsets);
    }

    @Override
    public sw5 f(int i) {
        return sw5.c(this.c.getInsets(ddd.a(i)));
    }

    @Override
    public sw5 g(int i) {
        return sw5.c(this.c.getInsetsIgnoringVisibility(ddd.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(ddd.a(i));
    }
}

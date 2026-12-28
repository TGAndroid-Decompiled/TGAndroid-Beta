package defpackage;

import android.view.WindowInsets;
public final class c0g extends b0g {
    public static final g0g s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = g0g.h(null, windowInsets);
    }

    public c0g(g0g g0gVar, WindowInsets windowInsets) {
        super(g0gVar, windowInsets);
    }

    @Override
    public dx5 f(int i) {
        return dx5.c(this.c.getInsets(f0g.a(i)));
    }

    @Override
    public dx5 g(int i) {
        return dx5.c(this.c.getInsetsIgnoringVisibility(f0g.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(f0g.a(i));
    }
}

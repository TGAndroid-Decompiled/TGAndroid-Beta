package defpackage;

import android.view.WindowInsets;
public final class s9f extends r9f {
    public static final w9f s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = w9f.h(null, windowInsets);
    }

    public s9f(w9f w9fVar, WindowInsets windowInsets) {
        super(w9fVar, windowInsets);
    }

    @Override
    public t26 f(int i) {
        return t26.c(this.c.getInsets(v9f.a(i)));
    }

    @Override
    public t26 g(int i) {
        return t26.c(this.c.getInsetsIgnoringVisibility(v9f.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(v9f.a(i));
    }
}

package defpackage;

import android.view.WindowInsets;
public final class e5d extends d5d {
    public static final i5d s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = i5d.h(null, windowInsets);
    }

    public e5d(i5d i5dVar, WindowInsets windowInsets) {
        super(i5dVar, windowInsets);
    }

    @Override
    public lr5 f(int i) {
        return lr5.c(this.c.getInsets(h5d.a(i)));
    }

    @Override
    public lr5 g(int i) {
        return lr5.c(this.c.getInsetsIgnoringVisibility(h5d.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(h5d.a(i));
    }
}

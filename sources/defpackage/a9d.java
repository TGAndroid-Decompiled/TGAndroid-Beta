package defpackage;

import android.view.WindowInsets;
public final class a9d extends z8d {
    public static final e9d s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = e9d.h(null, windowInsets);
    }

    public a9d(e9d e9dVar, WindowInsets windowInsets) {
        super(e9dVar, windowInsets);
    }

    @Override
    public fu5 f(int i) {
        return fu5.c(this.c.getInsets(d9d.a(i)));
    }

    @Override
    public fu5 g(int i) {
        return fu5.c(this.c.getInsetsIgnoringVisibility(d9d.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(d9d.a(i));
    }
}

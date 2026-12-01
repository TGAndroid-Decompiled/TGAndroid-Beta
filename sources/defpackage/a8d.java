package defpackage;

import android.view.WindowInsets;
public final class a8d extends z7d {
    public static final e8d s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = e8d.h(null, windowInsets);
    }

    public a8d(e8d e8dVar, WindowInsets windowInsets) {
        super(e8dVar, windowInsets);
    }

    @Override
    public lt5 f(int i) {
        return lt5.c(this.c.getInsets(d8d.a(i)));
    }

    @Override
    public lt5 g(int i) {
        return lt5.c(this.c.getInsetsIgnoringVisibility(d8d.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(d8d.a(i));
    }
}

package defpackage;

import android.view.WindowInsets;
public final class b8d extends a8d {
    public static final f8d s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = f8d.h(null, windowInsets);
    }

    public b8d(f8d f8dVar, WindowInsets windowInsets) {
        super(f8dVar, windowInsets);
    }

    @Override
    public kt5 f(int i) {
        return kt5.c(this.c.getInsets(e8d.a(i)));
    }

    @Override
    public kt5 g(int i) {
        return kt5.c(this.c.getInsetsIgnoringVisibility(e8d.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(e8d.a(i));
    }
}

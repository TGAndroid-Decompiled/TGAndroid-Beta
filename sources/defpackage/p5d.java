package defpackage;

import android.view.WindowInsets;
public final class p5d extends o5d {
    public static final t5d s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = t5d.h(null, windowInsets);
    }

    public p5d(t5d t5dVar, WindowInsets windowInsets) {
        super(t5dVar, windowInsets);
    }

    @Override
    public gs5 f(int i) {
        return gs5.c(this.c.getInsets(s5d.a(i)));
    }

    @Override
    public gs5 g(int i) {
        return gs5.c(this.c.getInsetsIgnoringVisibility(s5d.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(s5d.a(i));
    }
}

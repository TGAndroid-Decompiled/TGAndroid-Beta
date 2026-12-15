package defpackage;

import android.view.WindowInsets;
public final class ldd extends kdd {
    public static final pdd s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = pdd.h(null, windowInsets);
    }

    public ldd(pdd pddVar, WindowInsets windowInsets) {
        super(pddVar, windowInsets);
    }

    @Override
    public vw5 f(int i) {
        return vw5.c(this.c.getInsets(odd.a(i)));
    }

    @Override
    public vw5 g(int i) {
        return vw5.c(this.c.getInsetsIgnoringVisibility(odd.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(odd.a(i));
    }
}

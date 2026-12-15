package defpackage;

import android.view.WindowInsets;
public final class jdd extends idd {
    public static final ndd s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = ndd.h(null, windowInsets);
    }

    public jdd(ndd nddVar, WindowInsets windowInsets) {
        super(nddVar, windowInsets);
    }

    @Override
    public uw5 f(int i) {
        return uw5.c(this.c.getInsets(mdd.a(i)));
    }

    @Override
    public uw5 g(int i) {
        return uw5.c(this.c.getInsetsIgnoringVisibility(mdd.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(mdd.a(i));
    }
}

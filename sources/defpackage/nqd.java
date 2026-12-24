package defpackage;

import android.view.WindowInsets;
public final class nqd extends mqd {
    public static final rqd s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = rqd.h(null, windowInsets);
    }

    public nqd(rqd rqdVar, WindowInsets windowInsets) {
        super(rqdVar, windowInsets);
    }

    @Override
    public b36 f(int i) {
        return b36.c(this.c.getInsets(qqd.a(i)));
    }

    @Override
    public b36 g(int i) {
        return b36.c(this.c.getInsetsIgnoringVisibility(qqd.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(qqd.a(i));
    }
}

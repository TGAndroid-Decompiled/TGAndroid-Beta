package defpackage;

import android.view.WindowInsets;
public final class mbg extends lbg {
    public static final qbg s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = qbg.h(null, windowInsets);
    }

    public mbg(qbg qbgVar, WindowInsets windowInsets) {
        super(qbgVar, windowInsets);
    }

    @Override
    public ut5 f(int i) {
        return ut5.c(this.c.getInsets(pbg.a(i)));
    }

    @Override
    public ut5 g(int i) {
        return ut5.c(this.c.getInsetsIgnoringVisibility(pbg.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(pbg.a(i));
    }
}

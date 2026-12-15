package defpackage;

import android.view.WindowInsets;
public final class ndd extends mdd {
    public static final rdd s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = rdd.h(null, windowInsets);
    }

    public ndd(rdd rddVar, WindowInsets windowInsets) {
        super(rddVar, windowInsets);
    }

    @Override
    public xw5 f(int i) {
        return xw5.c(this.c.getInsets(qdd.a(i)));
    }

    @Override
    public xw5 g(int i) {
        return xw5.c(this.c.getInsetsIgnoringVisibility(qdd.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(qdd.a(i));
    }
}

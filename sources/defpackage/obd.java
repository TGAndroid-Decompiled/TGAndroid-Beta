package defpackage;

import android.view.WindowInsets;
public final class obd extends nbd {
    public static final sbd s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = sbd.h(null, windowInsets);
    }

    public obd(sbd sbdVar, WindowInsets windowInsets) {
        super(sbdVar, windowInsets);
    }

    @Override
    public yv5 f(int i) {
        return yv5.c(this.c.getInsets(rbd.a(i)));
    }

    @Override
    public yv5 g(int i) {
        return yv5.c(this.c.getInsetsIgnoringVisibility(rbd.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(rbd.a(i));
    }
}

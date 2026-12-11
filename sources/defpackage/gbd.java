package defpackage;

import android.view.WindowInsets;
public final class gbd extends fbd {
    public static final kbd s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = kbd.h(null, windowInsets);
    }

    public gbd(kbd kbdVar, WindowInsets windowInsets) {
        super(kbdVar, windowInsets);
    }

    @Override
    public xv5 f(int i) {
        return xv5.c(this.c.getInsets(jbd.a(i)));
    }

    @Override
    public xv5 g(int i) {
        return xv5.c(this.c.getInsetsIgnoringVisibility(jbd.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(jbd.a(i));
    }
}

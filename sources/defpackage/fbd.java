package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class fbd extends ebd {
    public static final kbd r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = kbd.h(null, windowInsets);
    }

    public fbd(kbd kbdVar, WindowInsets windowInsets) {
        super(kbdVar, windowInsets);
    }

    @Override
    public xv5 f(int i) {
        return xv5.c(this.c.getInsets(ibd.a(i)));
    }

    @Override
    public xv5 g(int i) {
        return xv5.c(this.c.getInsetsIgnoringVisibility(ibd.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(ibd.a(i));
    }

    @Override
    public final void d(View view) {
    }
}

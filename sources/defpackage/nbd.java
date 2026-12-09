package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class nbd extends mbd {
    public static final sbd r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = sbd.h(null, windowInsets);
    }

    public nbd(sbd sbdVar, WindowInsets windowInsets) {
        super(sbdVar, windowInsets);
    }

    @Override
    public yv5 f(int i) {
        return yv5.c(this.c.getInsets(qbd.a(i)));
    }

    @Override
    public yv5 g(int i) {
        return yv5.c(this.c.getInsetsIgnoringVisibility(qbd.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(qbd.a(i));
    }

    @Override
    public final void d(View view) {
    }
}

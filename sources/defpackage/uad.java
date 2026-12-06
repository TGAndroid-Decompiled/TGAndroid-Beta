package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class uad extends tad {
    public static final zad r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = zad.h(null, windowInsets);
    }

    public uad(zad zadVar, WindowInsets windowInsets) {
        super(zadVar, windowInsets);
    }

    @Override
    public uu5 f(int i) {
        return uu5.c(this.c.getInsets(xad.a(i)));
    }

    @Override
    public uu5 g(int i) {
        return uu5.c(this.c.getInsetsIgnoringVisibility(xad.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(xad.a(i));
    }

    @Override
    public final void d(View view) {
    }
}

package defpackage;

import android.view.WindowInsets;
public final class vad extends uad {
    public static final zad s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = zad.h(null, windowInsets);
    }

    public vad(zad zadVar, WindowInsets windowInsets) {
        super(zadVar, windowInsets);
    }

    @Override
    public uu5 f(int i) {
        return uu5.c(this.c.getInsets(yad.a(i)));
    }

    @Override
    public uu5 g(int i) {
        return uu5.c(this.c.getInsetsIgnoringVisibility(yad.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(yad.a(i));
    }
}

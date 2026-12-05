package defpackage;

import android.view.WindowInsets;
public final class pad extends oad {
    public static final tad s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = tad.h(null, windowInsets);
    }

    public pad(tad tadVar, WindowInsets windowInsets) {
        super(tadVar, windowInsets);
    }

    @Override
    public nu5 f(int i) {
        return nu5.c(this.c.getInsets(sad.a(i)));
    }

    @Override
    public nu5 g(int i) {
        return nu5.c(this.c.getInsetsIgnoringVisibility(sad.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(sad.a(i));
    }
}

package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class oad extends nad {
    public static final tad r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = tad.h(null, windowInsets);
    }

    public oad(tad tadVar, WindowInsets windowInsets) {
        super(tadVar, windowInsets);
    }

    @Override
    public nu5 f(int i) {
        return nu5.c(this.c.getInsets(rad.a(i)));
    }

    @Override
    public nu5 g(int i) {
        return nu5.c(this.c.getInsetsIgnoringVisibility(rad.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(rad.a(i));
    }

    @Override
    public final void d(View view) {
    }
}

package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class b0g extends a0g {
    public static final g0g r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = g0g.h(null, windowInsets);
    }

    public b0g(g0g g0gVar, WindowInsets windowInsets) {
        super(g0gVar, windowInsets);
    }

    @Override
    public dx5 f(int i) {
        return dx5.c(this.c.getInsets(e0g.a(i)));
    }

    @Override
    public dx5 g(int i) {
        return dx5.c(this.c.getInsetsIgnoringVisibility(e0g.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(e0g.a(i));
    }

    @Override
    public final void d(View view) {
    }
}

package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class d5d extends c5d {
    public static final i5d r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = i5d.h(null, windowInsets);
    }

    public d5d(i5d i5dVar, WindowInsets windowInsets) {
        super(i5dVar, windowInsets);
    }

    @Override
    public lr5 f(int i) {
        return lr5.c(this.c.getInsets(g5d.a(i)));
    }

    @Override
    public lr5 g(int i) {
        return lr5.c(this.c.getInsetsIgnoringVisibility(g5d.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(g5d.a(i));
    }

    @Override
    public final void d(View view) {
    }
}

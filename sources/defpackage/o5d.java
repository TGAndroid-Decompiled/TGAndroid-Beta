package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class o5d extends n5d {
    public static final t5d r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = t5d.h(null, windowInsets);
    }

    public o5d(t5d t5dVar, WindowInsets windowInsets) {
        super(t5dVar, windowInsets);
    }

    @Override
    public gs5 f(int i) {
        return gs5.c(this.c.getInsets(r5d.a(i)));
    }

    @Override
    public gs5 g(int i) {
        return gs5.c(this.c.getInsetsIgnoringVisibility(r5d.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(r5d.a(i));
    }

    @Override
    public final void d(View view) {
    }
}

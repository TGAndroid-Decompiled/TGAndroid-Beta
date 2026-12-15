package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class kdd extends jdd {
    public static final pdd r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = pdd.h(null, windowInsets);
    }

    public kdd(pdd pddVar, WindowInsets windowInsets) {
        super(pddVar, windowInsets);
    }

    @Override
    public vw5 f(int i) {
        return vw5.c(this.c.getInsets(ndd.a(i)));
    }

    @Override
    public vw5 g(int i) {
        return vw5.c(this.c.getInsetsIgnoringVisibility(ndd.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(ndd.a(i));
    }

    @Override
    public final void d(View view) {
    }
}

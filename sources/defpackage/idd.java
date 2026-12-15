package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class idd extends hdd {
    public static final ndd r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = ndd.h(null, windowInsets);
    }

    public idd(ndd nddVar, WindowInsets windowInsets) {
        super(nddVar, windowInsets);
    }

    @Override
    public uw5 f(int i) {
        return uw5.c(this.c.getInsets(ldd.a(i)));
    }

    @Override
    public uw5 g(int i) {
        return uw5.c(this.c.getInsetsIgnoringVisibility(ldd.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(ldd.a(i));
    }

    @Override
    public final void d(View view) {
    }
}

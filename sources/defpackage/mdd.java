package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class mdd extends ldd {
    public static final rdd r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = rdd.h(null, windowInsets);
    }

    public mdd(rdd rddVar, WindowInsets windowInsets) {
        super(rddVar, windowInsets);
    }

    @Override
    public xw5 f(int i) {
        return xw5.c(this.c.getInsets(pdd.a(i)));
    }

    @Override
    public xw5 g(int i) {
        return xw5.c(this.c.getInsetsIgnoringVisibility(pdd.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(pdd.a(i));
    }

    @Override
    public final void d(View view) {
    }
}

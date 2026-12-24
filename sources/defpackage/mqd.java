package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class mqd extends lqd {
    public static final rqd r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = rqd.h(null, windowInsets);
    }

    public mqd(rqd rqdVar, WindowInsets windowInsets) {
        super(rqdVar, windowInsets);
    }

    @Override
    public b36 f(int i) {
        return b36.c(this.c.getInsets(pqd.a(i)));
    }

    @Override
    public b36 g(int i) {
        return b36.c(this.c.getInsetsIgnoringVisibility(pqd.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(pqd.a(i));
    }

    @Override
    public final void d(View view) {
    }
}

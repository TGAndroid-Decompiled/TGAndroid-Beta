package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class lbg extends kbg {
    public static final qbg r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = qbg.h(null, windowInsets);
    }

    public lbg(qbg qbgVar, WindowInsets windowInsets) {
        super(qbgVar, windowInsets);
    }

    @Override
    public ut5 f(int i) {
        return ut5.c(this.c.getInsets(obg.a(i)));
    }

    @Override
    public ut5 g(int i) {
        return ut5.c(this.c.getInsetsIgnoringVisibility(obg.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(obg.a(i));
    }

    @Override
    public final void d(View view) {
    }
}

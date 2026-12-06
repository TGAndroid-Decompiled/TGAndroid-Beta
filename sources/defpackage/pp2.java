package defpackage;

import android.view.View;
import java.io.Serializable;
public final class pp2 implements kkc, lkc, by7, xj7 {
    public final sp2 a;

    public pp2(sp2 sp2Var) {
        this.a = sp2Var;
    }

    @Override
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.d0(yfcVar, view));
    }

    @Override
    public final void i(boolean z) {
        sp2 sp2Var = this.a;
        sp2Var.finishFragment();
        sp2Var.getNotificationCenter().k(yt7.L2, Long.valueOf(-sp2Var.c), null, sp2Var.J, Boolean.valueOf(z));
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.c0((yfc) obj);
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        uu5 f = zadVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return zad.b;
    }
}

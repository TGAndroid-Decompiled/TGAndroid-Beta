package defpackage;

import android.view.View;
import java.io.Serializable;
public final class tp2 implements vkc, wkc, ty7, qk7 {
    public final wp2 a;

    public tp2(wp2 wp2Var) {
        this.a = wp2Var;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        xv5 f = kbdVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return kbd.b;
    }

    @Override
    public final void f(boolean z) {
        wp2 wp2Var = this.a;
        wp2Var.finishFragment();
        wp2Var.getNotificationCenter().k(ru7.L2, Long.valueOf(-wp2Var.c), null, wp2Var.J, Boolean.valueOf(z));
    }

    @Override
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.e0(ggcVar, view));
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.d0((ggc) obj);
    }
}

package defpackage;

import android.view.View;
import java.io.Serializable;
public final class kp2 implements nic, oic, kw7, fj7 {
    public final np2 a;

    public kp2(np2 np2Var) {
        this.a = np2Var;
    }

    @Override
    public final Boolean e(bec becVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.d0(becVar, view));
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.c0((bec) obj);
    }

    @Override
    public final void i(boolean z) {
        np2 np2Var = this.a;
        np2Var.finishFragment();
        np2Var.getNotificationCenter().k(ds7.J2, Long.valueOf(-np2Var.c), null, np2Var.J, Boolean.valueOf(z));
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        eu5 f = d9dVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return d9d.b;
    }
}

package defpackage;

import android.view.View;
import java.io.Serializable;
public final class eo2 implements lgc, mgc, qu7, mh7 {
    public final ho2 a;

    public eo2(ho2 ho2Var) {
        this.a = ho2Var;
    }

    @Override
    public final void A(boolean z) {
        ho2 ho2Var = this.a;
        ho2Var.finishFragment();
        ho2Var.getNotificationCenter().k(lq7.J2, Long.valueOf(-ho2Var.c), null, ho2Var.J, Boolean.valueOf(z));
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        os5 f = a7dVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return a7d.b;
    }

    @Override
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.c0(accVar, view));
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.b0((acc) obj);
    }
}

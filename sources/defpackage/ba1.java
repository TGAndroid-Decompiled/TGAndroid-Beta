package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ba1 implements kkc, lkc, by7 {
    public final oa1 a;

    public ba1(oa1 oa1Var) {
        this.a = oa1Var;
    }

    @Override
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = yfcVar.H;
        if (obj instanceof la1) {
            this.a.a0(((la1) obj).c, (ka1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.j0((yfc) obj, (View) obj2);
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        return this.a.onInsetsInternal(view, zadVar);
    }
}

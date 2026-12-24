package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ns2 implements iyc, jyc, x78, vs7 {
    public final qs2 a;

    public ns2(qs2 qs2Var) {
        this.a = qs2Var;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        b36 f = rqdVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return rqd.b;
    }

    @Override
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(htcVar, view));
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.j0((htc) obj);
    }

    @Override
    public final void p(boolean z) {
        qs2 qs2Var = this.a;
        qs2Var.finishFragment();
        qs2Var.getNotificationCenter().k(j38.L2, Long.valueOf(-qs2Var.c), null, qs2Var.M, Boolean.valueOf(z));
    }
}

package defpackage;

import android.view.View;
import java.io.Serializable;
public final class lp2 implements oic, pic, lw7, gj7 {
    public final op2 a;

    public lp2(op2 op2Var) {
        this.a = op2Var;
    }

    @Override
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.d0(cecVar, view));
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.c0((cec) obj);
    }

    @Override
    public final void i(boolean z) {
        op2 op2Var = this.a;
        op2Var.finishFragment();
        op2Var.getNotificationCenter().k(es7.J2, Long.valueOf(-op2Var.c), null, op2Var.J, Boolean.valueOf(z));
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        gu5 f = d9dVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return d9d.b;
    }
}

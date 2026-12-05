package defpackage;

import android.view.View;
import java.io.Serializable;
public final class lp2 implements dkc, ekc, ux7, rj7 {
    public final op2 a;

    public lp2(op2 op2Var) {
        this.a = op2Var;
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        nu5 f = tadVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return tad.b;
    }

    @Override
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.d0(rfcVar, view));
    }

    @Override
    public final void g(boolean z) {
        op2 op2Var = this.a;
        op2Var.finishFragment();
        op2Var.getNotificationCenter().k(rt7.L2, Long.valueOf(-op2Var.c), null, op2Var.J, Boolean.valueOf(z));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.c0((rfc) obj);
    }
}

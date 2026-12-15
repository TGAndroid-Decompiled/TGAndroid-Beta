package defpackage;

import android.view.View;
import java.io.Serializable;
public final class fq2 implements vmc, wmc, vz7, ql7 {
    public final iq2 a;

    public fq2(iq2 iq2Var) {
        this.a = iq2Var;
    }

    @Override
    public final Boolean i(gic gicVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.e0(gicVar, view));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.d0((gic) obj);
    }

    @Override
    public final void n(boolean z) {
        iq2 iq2Var = this.a;
        iq2Var.finishFragment();
        iq2Var.getNotificationCenter().k(rv7.L2, Long.valueOf(-iq2Var.c), null, iq2Var.J, Boolean.valueOf(z));
    }

    @Override
    public final ndd r1(View view, ndd nddVar) {
        uw5 f = nddVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return ndd.b;
    }
}

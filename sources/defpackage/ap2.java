package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ap2 implements pfc, qfc, st7, fh7 {
    public final dp2 a;

    public ap2(dp2 dp2Var) {
        this.a = dp2Var;
    }

    @Override
    public final void A(boolean z) {
        dp2 dp2Var = this.a;
        dp2Var.finishFragment();
        dp2Var.getNotificationCenter().k(op7.J2, Long.valueOf(-dp2Var.c), null, dp2Var.J, Boolean.valueOf(z));
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        gs5 f = t5dVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return t5d.b;
    }

    @Override
    public final Boolean d(ebc ebcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.d0(ebcVar, view));
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.c0((ebc) obj);
    }
}

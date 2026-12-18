package defpackage;

import android.view.View;
import java.io.Serializable;
public final class kr2 implements wvc, xvc, i68, jr7 {
    public final nr2 a;

    public kr2(nr2 nr2Var) {
        this.a = nr2Var;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        u16 f = codVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return cod.b;
    }

    @Override
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(zqcVar, view));
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.j0((zqc) obj);
    }

    @Override
    public final void m(boolean z) {
        nr2 nr2Var = this.a;
        nr2Var.finishFragment();
        nr2Var.getNotificationCenter().k(v18.L2, Long.valueOf(-nr2Var.c), null, nr2Var.M, Boolean.valueOf(z));
    }
}

package defpackage;

import android.view.View;
import java.io.Serializable;
public final class up2 implements elc, flc, gz7, dl7 {
    public final xp2 a;

    public up2(xp2 xp2Var) {
        this.a = xp2Var;
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        yv5 f = sbdVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return sbd.b;
    }

    @Override
    public final void g(boolean z) {
        xp2 xp2Var = this.a;
        xp2Var.finishFragment();
        xp2Var.getNotificationCenter().k(dv7.L2, Long.valueOf(-xp2Var.c), null, xp2Var.J, Boolean.valueOf(z));
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.c0((sgc) obj);
    }

    @Override
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.d0(sgcVar, view));
    }
}

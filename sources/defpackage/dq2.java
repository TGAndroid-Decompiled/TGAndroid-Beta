package defpackage;

import android.view.View;
import java.io.Serializable;
public final class dq2 implements aqc, bqc, l18, vm7 {
    public final gq2 a;

    public dq2(gq2 gq2Var) {
        this.a = gq2Var;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        hx5 f = bhdVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return bhd.b;
    }

    @Override
    public final Boolean d(ykc ykcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.d0(ykcVar, view));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.c0((ykc) obj);
    }

    @Override
    public final void p(boolean z) {
        gq2 gq2Var = this.a;
        gq2Var.finishFragment();
        gq2Var.getNotificationCenter().k(xw7.L2, Long.valueOf(-gq2Var.c), null, gq2Var.J, Boolean.valueOf(z));
    }
}

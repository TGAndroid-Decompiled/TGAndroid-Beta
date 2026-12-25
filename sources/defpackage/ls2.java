package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ls2 implements axc, bxc, a78, hs7 {
    public final os2 a;

    public ls2(os2 os2Var) {
        this.a = os2Var;
    }

    @Override
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(yrcVar, view));
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.j0((yrc) obj);
    }

    @Override
    public final void p(boolean z) {
        os2 os2Var = this.a;
        os2Var.finishFragment();
        os2Var.getNotificationCenter().k(v28.L2, Long.valueOf(-os2Var.c), null, os2Var.M, Boolean.valueOf(z));
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        x26 f = ipdVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return ipd.b;
    }
}

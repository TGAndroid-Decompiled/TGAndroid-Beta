package defpackage;

import android.view.View;
import java.io.Serializable;
public final class rp2 implements sbf, tbf, t18, tm7 {
    public final up2 a;

    public rp2(up2 up2Var) {
        this.a = up2Var;
    }

    @Override
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.l0(v6fVar, view));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.k0((v6f) obj);
    }

    @Override
    public final void n(boolean z) {
        up2 up2Var = this.a;
        up2Var.finishFragment();
        up2Var.getNotificationCenter().k(ex7.L2, Long.valueOf(-up2Var.c), null, up2Var.M, Boolean.valueOf(z));
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        ex5 f = b4gVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return b4g.b;
    }
}

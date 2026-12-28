package defpackage;

import android.view.View;
import java.io.Serializable;
public final class qp2 implements b8f, c8f, c08, ol7 {
    public final tp2 a;

    public qp2(tp2 tp2Var) {
        this.a = tp2Var;
    }

    @Override
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.l0(d3fVar, view));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.k0((d3f) obj);
    }

    @Override
    public final void n(boolean z) {
        tp2 tp2Var = this.a;
        tp2Var.finishFragment();
        tp2Var.getNotificationCenter().k(yv7.L2, Long.valueOf(-tp2Var.c), null, tp2Var.M, Boolean.valueOf(z));
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        dx5 f = g0gVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return g0g.b;
    }
}

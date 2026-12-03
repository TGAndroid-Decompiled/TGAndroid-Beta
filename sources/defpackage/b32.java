package defpackage;

import android.view.View;
import java.io.Serializable;
public final class b32 implements u22, oic, pic {
    public final h32 a;

    public b32(h32 h32Var) {
        this.a = h32Var;
    }

    @Override
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(cecVar, view);
        return Boolean.TRUE;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.d0((cec) obj, (View) obj2);
    }

    @Override
    public final float get() {
        h32 h32Var = this.a;
        float bottom = h32Var.L.getBottom();
        vl3 vl3Var = h32Var.O;
        if (vl3Var == null) {
            return bottom;
        }
        return Math.max(bottom, pl.T1(bottom, ((vl3Var.getPaddingBottom() + (vl3Var.getPaddingTop() + vl3Var.getTop())) + vl3Var.getMetadata().g.a) - pl.M(14.0f), vl3Var.getMetadata().c.a));
    }
}

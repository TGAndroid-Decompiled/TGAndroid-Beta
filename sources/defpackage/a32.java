package defpackage;

import android.view.View;
import java.io.Serializable;
public final class a32 implements t22, sbf, tbf {
    public final g32 a;

    public a32(g32 g32Var) {
        this.a = g32Var;
    }

    @Override
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        this.a.e0(v6fVar, view);
        return Boolean.TRUE;
    }

    @Override
    public final float get() {
        g32 g32Var = this.a;
        float bottom = g32Var.O.getBottom();
        dn3 dn3Var = g32Var.R;
        if (dn3Var == null) {
            return bottom;
        }
        return Math.max(bottom, nm.V1(bottom, ((dn3Var.getPaddingBottom() + (dn3Var.getPaddingTop() + dn3Var.getTop())) + dn3Var.getMetadata().g.a) - nm.M(14.0f), dn3Var.getMetadata().c.a));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.e0((v6f) obj, (View) obj2);
    }
}

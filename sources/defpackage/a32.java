package defpackage;

import android.view.View;
import java.io.Serializable;
public final class a32 implements t22, dkc, ekc {
    public final g32 a;

    public a32(g32 g32Var) {
        this.a = g32Var;
    }

    @Override
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(rfcVar, view);
        return Boolean.TRUE;
    }

    @Override
    public final float get() {
        g32 g32Var = this.a;
        float bottom = g32Var.L.getBottom();
        ul3 ul3Var = g32Var.O;
        if (ul3Var == null) {
            return bottom;
        }
        return Math.max(bottom, pl.T1(bottom, ((ul3Var.getPaddingBottom() + (ul3Var.getPaddingTop() + ul3Var.getTop())) + ul3Var.getMetadata().g.a) - pl.M(14.0f), ul3Var.getMetadata().c.a));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.d0((rfc) obj, (View) obj2);
    }
}

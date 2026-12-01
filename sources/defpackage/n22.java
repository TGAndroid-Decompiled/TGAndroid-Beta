package defpackage;

import android.view.View;
import java.io.Serializable;
public final class n22 implements g22, nhc, ohc {
    public final t22 a;

    public n22(t22 t22Var) {
        this.a = t22Var;
    }

    @Override
    public final Boolean e(cdc cdcVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(cdcVar, view);
        return Boolean.TRUE;
    }

    @Override
    public final float get() {
        t22 t22Var = this.a;
        float bottom = t22Var.L.getBottom();
        bl3 bl3Var = t22Var.O;
        if (bl3Var == null) {
            return bottom;
        }
        return Math.max(bottom, gl.S1(bottom, ((bl3Var.getPaddingBottom() + (bl3Var.getPaddingTop() + bl3Var.getTop())) + bl3Var.getMetadata().g.a) - gl.M(14.0f), bl3Var.getMetadata().c.a));
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.d0((cdc) obj, (View) obj2);
    }
}

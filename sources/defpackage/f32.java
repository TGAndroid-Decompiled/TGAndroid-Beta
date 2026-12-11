package defpackage;

import android.view.View;
import java.io.Serializable;
public final class f32 implements y22, vkc, wkc {
    public final l32 a;

    public f32(l32 l32Var) {
        this.a = l32Var;
    }

    @Override
    public final float get() {
        l32 l32Var = this.a;
        float bottom = l32Var.L.getBottom();
        dm3 dm3Var = l32Var.O;
        if (dm3Var == null) {
            return bottom;
        }
        return Math.max(bottom, am.U1(bottom, ((dm3Var.getPaddingBottom() + (dm3Var.getPaddingTop() + dm3Var.getTop())) + dm3Var.getMetadata().g.a) - am.M(14.0f), dm3Var.getMetadata().c.a));
    }

    @Override
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(ggcVar, view);
        return Boolean.TRUE;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.d0((ggc) obj, (View) obj2);
    }
}

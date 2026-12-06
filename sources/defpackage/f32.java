package defpackage;

import android.view.View;
import java.io.Serializable;
public final class f32 implements y22, kkc, lkc {
    public final l32 a;

    public f32(l32 l32Var) {
        this.a = l32Var;
    }

    @Override
    public final float get() {
        l32 l32Var = this.a;
        float bottom = l32Var.L.getBottom();
        am3 am3Var = l32Var.O;
        if (am3Var == null) {
            return bottom;
        }
        return Math.max(bottom, ul.T1(bottom, ((am3Var.getPaddingBottom() + (am3Var.getPaddingTop() + am3Var.getTop())) + am3Var.getMetadata().g.a) - ul.M(14.0f), am3Var.getMetadata().c.a));
    }

    @Override
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(yfcVar, view);
        return Boolean.TRUE;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.d0((yfc) obj, (View) obj2);
    }
}

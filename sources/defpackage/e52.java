package defpackage;

import android.view.View;
import java.io.Serializable;
public final class e52 implements x42, iyc, jyc {
    public final k52 a;

    public e52(k52 k52Var) {
        this.a = k52Var;
    }

    @Override
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(htcVar, view);
        return Boolean.TRUE;
    }

    @Override
    public final float get() {
        k52 k52Var = this.a;
        float bottom = k52Var.O.getBottom();
        jq3 jq3Var = k52Var.R;
        if (jq3Var == null) {
            return bottom;
        }
        return Math.max(bottom, cn.V1(bottom, ((jq3Var.getPaddingBottom() + (jq3Var.getPaddingTop() + jq3Var.getTop())) + jq3Var.getMetadata().g.a) - cn.M(14.0f), jq3Var.getMetadata().c.a));
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.d0((htc) obj, (View) obj2);
    }
}

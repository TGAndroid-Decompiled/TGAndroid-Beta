package defpackage;

import android.view.View;
import java.io.Serializable;
public final class f32 implements y22, omc, pmc {
    public final l32 a;

    public f32(l32 l32Var) {
        this.a = l32Var;
    }

    @Override
    public final float get() {
        l32 l32Var = this.a;
        float bottom = l32Var.L.getBottom();
        qm3 qm3Var = l32Var.O;
        if (qm3Var == null) {
            return bottom;
        }
        return Math.max(bottom, bm.U1(bottom, ((qm3Var.getPaddingBottom() + (qm3Var.getPaddingTop() + qm3Var.getTop())) + qm3Var.getMetadata().g.a) - bm.M(14.0f), qm3Var.getMetadata().c.a));
    }

    @Override
    public final Boolean i(zhc zhcVar, View view, Integer num, Float f, Float f2) {
        this.a.e0(zhcVar, view);
        return Boolean.TRUE;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.e0((zhc) obj, (View) obj2);
    }
}

package defpackage;

import android.view.View;
import java.io.Serializable;
public final class j32 implements c32, elc, flc {
    public final p32 a;

    public j32(p32 p32Var) {
        this.a = p32Var;
    }

    @Override
    public final float get() {
        p32 p32Var = this.a;
        float bottom = p32Var.L.getBottom();
        em3 em3Var = p32Var.O;
        if (em3Var == null) {
            return bottom;
        }
        return Math.max(bottom, bm.U1(bottom, ((em3Var.getPaddingBottom() + (em3Var.getPaddingTop() + em3Var.getTop())) + em3Var.getMetadata().g.a) - bm.M(14.0f), em3Var.getMetadata().c.a));
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.d0((sgc) obj, (View) obj2);
    }

    @Override
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(sgcVar, view);
        return Boolean.TRUE;
    }
}

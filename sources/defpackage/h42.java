package defpackage;

import android.view.View;
import java.io.Serializable;
public final class h42 implements a42, wvc, xvc {
    public final n42 a;

    public h42(n42 n42Var) {
        this.a = n42Var;
    }

    @Override
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(zqcVar, view);
        return Boolean.TRUE;
    }

    @Override
    public final float get() {
        n42 n42Var = this.a;
        float bottom = n42Var.O.getBottom();
        ep3 ep3Var = n42Var.R;
        if (ep3Var == null) {
            return bottom;
        }
        return Math.max(bottom, cm.U1(bottom, ((ep3Var.getPaddingBottom() + (ep3Var.getPaddingTop() + ep3Var.getTop())) + ep3Var.getMetadata().g.a) - cm.M(14.0f), ep3Var.getMetadata().c.a));
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.d0((zqc) obj, (View) obj2);
    }
}

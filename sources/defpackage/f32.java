package defpackage;

import android.view.View;
import java.io.Serializable;
public final class f32 implements y22, anc, bnc {
    public final l32 a;

    public f32(l32 l32Var) {
        this.a = l32Var;
    }

    @Override
    public final float get() {
        l32 l32Var = this.a;
        float bottom = l32Var.L.getBottom();
        rm3 rm3Var = l32Var.O;
        if (rm3Var == null) {
            return bottom;
        }
        return Math.max(bottom, bm.U1(bottom, ((rm3Var.getPaddingBottom() + (rm3Var.getPaddingTop() + rm3Var.getTop())) + rm3Var.getMetadata().g.a) - bm.M(14.0f), rm3Var.getMetadata().c.a));
    }

    @Override
    public final Boolean i(kic kicVar, View view, Integer num, Float f, Float f2) {
        this.a.e0(kicVar, view);
        return Boolean.TRUE;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.e0((kic) obj, (View) obj2);
    }
}

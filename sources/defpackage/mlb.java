package defpackage;

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;
public final class mlb extends kv8 {
    public final xlb D0;

    public mlb(xlb xlbVar, Activity activity, cn0 cn0Var, v10 v10Var) {
        super(activity, cn0Var, v10Var);
        this.D0 = xlbVar;
    }

    @Override
    public final void a() {
        gib gibVar = this.d;
        if (gibVar != null && !gibVar.u) {
            if (this.n != null) {
                Matrix matrix = gibVar.n0;
                Matrix matrix2 = this.a0;
                matrix2.set(matrix);
                float width = 1.0f / getWidth();
                int i = this.d.k0;
                if (i < 0) {
                    i = this.f;
                }
                float f = width * i;
                float height = 1.0f / getHeight();
                int i2 = this.d.l0;
                if (i2 < 0) {
                    i2 = this.h;
                }
                matrix2.preScale(f, height * i2);
                matrix2.postScale(getWidth() / this.d.i0, getHeight() / this.d.j0);
                Matrix matrix3 = this.k0;
                matrix3.reset();
                this.j0.invert(matrix3);
                this.n.setTransform(matrix2);
                this.n.invalidate();
            }
            invalidate();
        }
        this.D0.h();
    }

    @Override
    public final void h() {
        blb blbVar;
        xlb xlbVar = this.D0;
        gib gibVar = xlbVar.L1;
        if (gibVar != null && gibVar.u && gibVar.K && (blbVar = xlbVar.w1) != null && blbVar.s0 != null) {
            for (int i = 0; i < xlbVar.w1.s0.getChildCount(); i++) {
                View childAt = xlbVar.w1.s0.getChildAt(i);
                if (childAt instanceof la7) {
                    ((la7) childAt).s();
                }
            }
        }
    }
}

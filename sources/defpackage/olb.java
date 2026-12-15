package defpackage;

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;
public final class olb extends mv8 {
    public final zlb D0;

    public olb(zlb zlbVar, Activity activity, cn0 cn0Var, v10 v10Var) {
        super(activity, cn0Var, v10Var);
        this.D0 = zlbVar;
    }

    @Override
    public final void a() {
        iib iibVar = this.d;
        if (iibVar != null && !iibVar.u) {
            if (this.n != null) {
                Matrix matrix = iibVar.n0;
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
        dlb dlbVar;
        zlb zlbVar = this.D0;
        iib iibVar = zlbVar.L1;
        if (iibVar != null && iibVar.u && iibVar.K && (dlbVar = zlbVar.w1) != null && dlbVar.s0 != null) {
            for (int i = 0; i < zlbVar.w1.s0.getChildCount(); i++) {
                View childAt = zlbVar.w1.s0.getChildAt(i);
                if (childAt instanceof na7) {
                    ((na7) childAt).s();
                }
            }
        }
    }
}

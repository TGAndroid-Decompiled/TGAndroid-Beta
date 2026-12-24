package defpackage;

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;
public final class nnb extends cx8 {
    public final xnb D0;

    public nnb(xnb xnbVar, Activity activity, an0 an0Var, v10 v10Var) {
        super(activity, an0Var, v10Var);
        this.D0 = xnbVar;
    }

    @Override
    public final void a() {
        hkb hkbVar = this.d;
        if (hkbVar != null && !hkbVar.u) {
            if (this.n != null) {
                Matrix matrix = hkbVar.n0;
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
        bnb bnbVar;
        xnb xnbVar = this.D0;
        hkb hkbVar = xnbVar.L1;
        if (hkbVar != null && hkbVar.u && hkbVar.K && (bnbVar = xnbVar.w1) != null && bnbVar.s0 != null) {
            for (int i = 0; i < xnbVar.w1.s0.getChildCount(); i++) {
                View childAt = xnbVar.w1.s0.getChildAt(i);
                if (childAt instanceof pb7) {
                    ((pb7) childAt).s();
                }
            }
        }
    }
}

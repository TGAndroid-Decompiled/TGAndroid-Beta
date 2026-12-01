package defpackage;

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;
public final class ggb extends ar8 {
    public final rgb D0;

    public ggb(rgb rgbVar, Activity activity, em0 em0Var, y00 y00Var) {
        super(activity, em0Var, y00Var);
        this.D0 = rgbVar;
    }

    @Override
    public final void a() {
        zcb zcbVar = this.d;
        if (zcbVar != null && !zcbVar.u) {
            if (this.n != null) {
                Matrix matrix = zcbVar.n0;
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
        vfb vfbVar;
        rgb rgbVar = this.D0;
        zcb zcbVar = rgbVar.L1;
        if (zcbVar != null && zcbVar.u && zcbVar.K && (vfbVar = rgbVar.w1) != null && vfbVar.H0 != null) {
            for (int i = 0; i < rgbVar.w1.H0.getChildCount(); i++) {
                View childAt = rgbVar.w1.H0.getChildAt(i);
                if (childAt instanceof j77) {
                    ((j77) childAt).s();
                }
            }
        }
    }
}

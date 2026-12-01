package defpackage;

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;
public final class jgb extends dr8 {
    public final ugb D0;

    public jgb(ugb ugbVar, Activity activity, em0 em0Var, y00 y00Var) {
        super(activity, em0Var, y00Var);
        this.D0 = ugbVar;
    }

    @Override
    public final void a() {
        cdb cdbVar = this.d;
        if (cdbVar != null && !cdbVar.u) {
            if (this.n != null) {
                Matrix matrix = cdbVar.n0;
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
        yfb yfbVar;
        ugb ugbVar = this.D0;
        cdb cdbVar = ugbVar.L1;
        if (cdbVar != null && cdbVar.u && cdbVar.K && (yfbVar = ugbVar.w1) != null && yfbVar.H0 != null) {
            for (int i = 0; i < ugbVar.w1.H0.getChildCount(); i++) {
                View childAt = ugbVar.w1.H0.getChildAt(i);
                if (childAt instanceof k77) {
                    ((k77) childAt).s();
                }
            }
        }
    }
}

package defpackage;

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;
public final class mjb extends av8 {
    public final xjb G0;

    public mjb(xjb xjbVar, Activity activity, tn0 tn0Var, p20 p20Var) {
        super(activity, tn0Var, p20Var);
        this.G0 = xjbVar;
    }

    @Override
    public final void a() {
        kgb kgbVar = this.d;
        if (kgbVar != null && !kgbVar.u) {
            if (this.n != null) {
                Matrix matrix = kgbVar.n0;
                Matrix matrix2 = this.d0;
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
                Matrix matrix3 = this.n0;
                matrix3.reset();
                this.m0.invert(matrix3);
                this.n.setTransform(matrix2);
                this.n.invalidate();
            }
            invalidate();
        }
        this.G0.h();
    }

    @Override
    public final void h() {
        bjb bjbVar;
        xjb xjbVar = this.G0;
        kgb kgbVar = xjbVar.O1;
        if (kgbVar != null && kgbVar.u && kgbVar.K && (bjbVar = xjbVar.z1) != null && bjbVar.v0 != null) {
            for (int i = 0; i < xjbVar.z1.v0.getChildCount(); i++) {
                View childAt = xjbVar.z1.v0.getChildAt(i);
                if (childAt instanceof ha7) {
                    ((ha7) childAt).s();
                }
            }
        }
    }
}

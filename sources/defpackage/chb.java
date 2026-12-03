package defpackage;

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;
public final class chb extends sr8 {
    public final nhb D0;

    public chb(nhb nhbVar, Activity activity, qm0 qm0Var, l10 l10Var) {
        super(activity, qm0Var, l10Var);
        this.D0 = nhbVar;
    }

    @Override
    public final void a() {
        vdb vdbVar = this.d;
        if (vdbVar != null && !vdbVar.u) {
            if (this.n != null) {
                Matrix matrix = vdbVar.n0;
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
        rgb rgbVar;
        nhb nhbVar = this.D0;
        vdb vdbVar = nhbVar.L1;
        if (vdbVar != null && vdbVar.u && vdbVar.K && (rgbVar = nhbVar.w1) != null && rgbVar.L0 != null) {
            for (int i = 0; i < nhbVar.w1.L0.getChildCount(); i++) {
                View childAt = nhbVar.w1.L0.getChildAt(i);
                if (childAt instanceof c87) {
                    ((c87) childAt).s();
                }
            }
        }
    }
}

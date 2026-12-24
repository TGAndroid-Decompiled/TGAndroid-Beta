package defpackage;

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;
public final class ivb extends s39 {
    public final svb G0;

    public ivb(svb svbVar, Activity activity, to0 to0Var, g30 g30Var) {
        super(activity, to0Var, g30Var);
        this.G0 = svbVar;
    }

    @Override
    public final void a() {
        bsb bsbVar = this.d;
        if (bsbVar != null && !bsbVar.u) {
            if (this.n != null) {
                Matrix matrix = bsbVar.n0;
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
        xub xubVar;
        svb svbVar = this.G0;
        bsb bsbVar = svbVar.O1;
        if (bsbVar != null && bsbVar.u && bsbVar.K && (xubVar = svbVar.z1) != null && xubVar.v0 != null) {
            for (int i = 0; i < svbVar.z1.v0.getChildCount(); i++) {
                View childAt = svbVar.z1.v0.getChildAt(i);
                if (childAt instanceof ph7) {
                    ((ph7) childAt).s();
                }
            }
        }
    }
}

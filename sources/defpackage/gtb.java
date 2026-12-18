package defpackage;

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;
public final class gtb extends f29 {
    public final qtb G0;

    public gtb(qtb qtbVar, Activity activity, tn0 tn0Var, f20 f20Var) {
        super(activity, tn0Var, f20Var);
        this.G0 = qtbVar;
    }

    @Override
    public final void a() {
        aqb aqbVar = this.d;
        if (aqbVar != null && !aqbVar.u) {
            if (this.n != null) {
                Matrix matrix = aqbVar.n0;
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
        vsb vsbVar;
        qtb qtbVar = this.G0;
        aqb aqbVar = qtbVar.O1;
        if (aqbVar != null && aqbVar.u && aqbVar.K && (vsbVar = qtbVar.z1) != null && vsbVar.v0 != null) {
            for (int i = 0; i < qtbVar.z1.v0.getChildCount(); i++) {
                View childAt = qtbVar.z1.v0.getChildAt(i);
                if (childAt instanceof dg7) {
                    ((dg7) childAt).s();
                }
            }
        }
    }
}

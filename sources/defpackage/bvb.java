package defpackage;

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;
public final class bvb extends n39 {
    public final lvb G0;

    public bvb(lvb lvbVar, Activity activity, po0 po0Var, e30 e30Var) {
        super(activity, po0Var, e30Var);
        this.G0 = lvbVar;
    }

    @Override
    public final void a() {
        urb urbVar = this.d;
        if (urbVar != null && !urbVar.u) {
            if (this.n != null) {
                Matrix matrix = urbVar.n0;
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
        qub qubVar;
        lvb lvbVar = this.G0;
        urb urbVar = lvbVar.O1;
        if (urbVar != null && urbVar.u && urbVar.K && (qubVar = lvbVar.z1) != null && qubVar.v0 != null) {
            for (int i = 0; i < lvbVar.z1.v0.getChildCount(); i++) {
                View childAt = lvbVar.z1.v0.getChildAt(i);
                if (childAt instanceof fh7) {
                    ((fh7) childAt).s();
                }
            }
        }
    }
}

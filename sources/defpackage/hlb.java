package defpackage;

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;
public final class hlb extends tw8 {
    public final rlb G0;

    public hlb(rlb rlbVar, Activity activity, tn0 tn0Var, p20 p20Var) {
        super(activity, tn0Var, p20Var);
        this.G0 = rlbVar;
    }

    @Override
    public final void a() {
        fib fibVar = this.d;
        if (fibVar != null && !fibVar.u) {
            if (this.n != null) {
                Matrix matrix = fibVar.n0;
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
        wkb wkbVar;
        rlb rlbVar = this.G0;
        fib fibVar = rlbVar.O1;
        if (fibVar != null && fibVar.u && fibVar.K && (wkbVar = rlbVar.z1) != null && wkbVar.v0 != null) {
            for (int i = 0; i < rlbVar.z1.v0.getChildCount(); i++) {
                View childAt = rlbVar.z1.v0.getChildAt(i);
                if (childAt instanceof nb7) {
                    ((nb7) childAt).s();
                }
            }
        }
    }
}

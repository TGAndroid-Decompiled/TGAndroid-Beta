package defpackage;

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;
public final class qjb extends gu8 {
    public final bkb D0;

    public qjb(bkb bkbVar, Activity activity, cn0 cn0Var, v10 v10Var) {
        super(activity, cn0Var, v10Var);
        this.D0 = bkbVar;
    }

    @Override
    public final void a() {
        kgb kgbVar = this.d;
        if (kgbVar != null && !kgbVar.u) {
            if (this.n != null) {
                Matrix matrix = kgbVar.n0;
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
        fjb fjbVar;
        bkb bkbVar = this.D0;
        kgb kgbVar = bkbVar.L1;
        if (kgbVar != null && kgbVar.u && kgbVar.K && (fjbVar = bkbVar.w1) != null && fjbVar.r0 != null) {
            for (int i = 0; i < bkbVar.w1.r0.getChildCount(); i++) {
                View childAt = bkbVar.w1.r0.getChildAt(i);
                if (childAt instanceof m97) {
                    ((m97) childAt).s();
                }
            }
        }
    }
}

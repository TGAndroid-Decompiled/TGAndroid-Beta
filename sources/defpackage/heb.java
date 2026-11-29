package defpackage;

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;
public final class heb extends ap8 {
    public final seb D0;

    public heb(seb sebVar, Activity activity, tm0 tm0Var, n10 n10Var) {
        super(activity, tm0Var, n10Var);
        this.D0 = sebVar;
    }

    @Override
    public final void a() {
        zab zabVar = this.d;
        if (zabVar != null && !zabVar.u) {
            if (this.n != null) {
                Matrix matrix = zabVar.n0;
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
        wdb wdbVar;
        seb sebVar = this.D0;
        zab zabVar = sebVar.L1;
        if (zabVar != null && zabVar.u && zabVar.K && (wdbVar = sebVar.w1) != null && wdbVar.H0 != null) {
            for (int i = 0; i < sebVar.w1.H0.getChildCount(); i++) {
                View childAt = sebVar.w1.H0.getChildAt(i);
                if (childAt instanceof c67) {
                    ((c67) childAt).s();
                }
            }
        }
    }
}

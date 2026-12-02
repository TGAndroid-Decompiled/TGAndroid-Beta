package defpackage;

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;
public final class dhb extends tr8 {
    public final ohb D0;

    public dhb(ohb ohbVar, Activity activity, qm0 qm0Var, l10 l10Var) {
        super(activity, qm0Var, l10Var);
        this.D0 = ohbVar;
    }

    @Override
    public final void a() {
        wdb wdbVar = this.d;
        if (wdbVar != null && !wdbVar.u) {
            if (this.n != null) {
                Matrix matrix = wdbVar.n0;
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
        sgb sgbVar;
        ohb ohbVar = this.D0;
        wdb wdbVar = ohbVar.L1;
        if (wdbVar != null && wdbVar.u && wdbVar.K && (sgbVar = ohbVar.w1) != null && sgbVar.L0 != null) {
            for (int i = 0; i < ohbVar.w1.L0.getChildCount(); i++) {
                View childAt = ohbVar.w1.L0.getChildAt(i);
                if (childAt instanceof d87) {
                    ((d87) childAt).s();
                }
            }
        }
    }
}

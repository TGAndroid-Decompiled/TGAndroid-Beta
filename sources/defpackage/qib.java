package defpackage;

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;
public final class qib extends dt8 {
    public final bjb D0;

    public qib(bjb bjbVar, Activity activity, rm0 rm0Var, m10 m10Var) {
        super(activity, rm0Var, m10Var);
        this.D0 = bjbVar;
    }

    @Override
    public final void a() {
        lfb lfbVar = this.d;
        if (lfbVar != null && !lfbVar.u) {
            if (this.n != null) {
                Matrix matrix = lfbVar.n0;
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
        fib fibVar;
        bjb bjbVar = this.D0;
        lfb lfbVar = bjbVar.L1;
        if (lfbVar != null && lfbVar.u && lfbVar.K && (fibVar = bjbVar.w1) != null && fibVar.L0 != null) {
            for (int i = 0; i < bjbVar.w1.L0.getChildCount(); i++) {
                View childAt = bjbVar.w1.L0.getChildAt(i);
                if (childAt instanceof o87) {
                    ((o87) childAt).s();
                }
            }
        }
    }
}

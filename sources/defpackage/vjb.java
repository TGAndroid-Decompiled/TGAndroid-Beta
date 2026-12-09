package defpackage;

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;
public final class vjb extends pu8 {
    public final gkb D0;

    public vjb(gkb gkbVar, Activity activity, bn0 bn0Var, w10 w10Var) {
        super(activity, bn0Var, w10Var);
        this.D0 = gkbVar;
    }

    @Override
    public final void a() {
        pgb pgbVar = this.d;
        if (pgbVar != null && !pgbVar.u) {
            if (this.n != null) {
                Matrix matrix = pgbVar.n0;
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
        kjb kjbVar;
        gkb gkbVar = this.D0;
        pgb pgbVar = gkbVar.L1;
        if (pgbVar != null && pgbVar.u && pgbVar.K && (kjbVar = gkbVar.w1) != null && kjbVar.r0 != null) {
            for (int i = 0; i < gkbVar.w1.r0.getChildCount(); i++) {
                View childAt = gkbVar.w1.r0.getChildAt(i);
                if (childAt instanceof z97) {
                    ((z97) childAt).s();
                }
            }
        }
    }
}

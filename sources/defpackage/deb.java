package defpackage;

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;
public final class deb extends ur8 {
    public final neb G0;

    public deb(neb nebVar, Activity activity, nn0 nn0Var, k20 k20Var) {
        super(activity, nn0Var, k20Var);
        this.G0 = nebVar;
    }

    @Override
    public final void a() {
        bbb bbbVar = this.d;
        if (bbbVar != null && !bbbVar.u) {
            if (this.n != null) {
                Matrix matrix = bbbVar.n0;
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
        sdb sdbVar;
        neb nebVar = this.G0;
        bbb bbbVar = nebVar.O1;
        if (bbbVar != null && bbbVar.u && bbbVar.K && (sdbVar = nebVar.z1) != null && sdbVar.v0 != null) {
            for (int i = 0; i < nebVar.z1.v0.getChildCount(); i++) {
                View childAt = nebVar.z1.v0.getChildAt(i);
                if (childAt instanceof l77) {
                    ((l77) childAt).s();
                }
            }
        }
    }
}

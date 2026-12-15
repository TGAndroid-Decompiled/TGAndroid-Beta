package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class ge8 implements fd9 {
    public final bf8 a;

    public ge8(bf8 bf8Var) {
        this.a = bf8Var;
    }

    @Override
    public final void m(View view, ud9 ud9Var, boolean z, boolean z2) {
        ra8 ra8Var = new ra8(this, ud9Var, view, (byte) 3);
        if (!z) {
            this.a.X(ra8Var);
        } else {
            ra8Var.run();
        }
    }

    @Override
    public final boolean n() {
        return true;
    }

    @Override
    public final boolean o() {
        ((xlb) this.a.r1).b(false);
        return false;
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void v() {
    }

    @Override
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}

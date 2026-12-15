package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class me8 implements ld9 {
    public final hf8 a;

    public me8(hf8 hf8Var) {
        this.a = hf8Var;
    }

    @Override
    public final void m(View view, ae9 ae9Var, boolean z, boolean z2) {
        xa8 xa8Var = new xa8(this, ae9Var, view, (byte) 3);
        if (!z) {
            this.a.X(xa8Var);
        } else {
            xa8Var.run();
        }
    }

    @Override
    public final boolean n() {
        return true;
    }

    @Override
    public final boolean o() {
        ((jmb) this.a.r1).b(false);
        return false;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void u() {
    }

    @Override
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}

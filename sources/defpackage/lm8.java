package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class lm8 implements ul9 {
    public final fn8 a;

    public lm8(fn8 fn8Var) {
        this.a = fn8Var;
    }

    @Override
    public final boolean F0() {
        return false;
    }

    @Override
    public final boolean S() {
        ((vvb) this.a.u1).b(false);
        return false;
    }

    @Override
    public final void o(View view, jm9 jm9Var, boolean z, boolean z2) {
        m98 m98Var = new m98(this, jm9Var, view, (byte) 10);
        if (!z) {
            this.a.X(m98Var);
        } else {
            m98Var.run();
        }
    }

    @Override
    public final boolean v() {
        return true;
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void s0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}

package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class pl8 implements al9 {
    public final jm8 a;

    public pl8(jm8 jm8Var) {
        this.a = jm8Var;
    }

    @Override
    public final boolean A() {
        ((evb) this.a.u1).b(false);
        return false;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final void y(View view, pl9 pl9Var, boolean z, boolean z2) {
        m98 m98Var = new m98(this, pl9Var, view, (byte) 9);
        if (!z) {
            this.a.X(m98Var);
        } else {
            m98Var.run();
        }
    }

    @Override
    public final boolean z() {
        return true;
    }

    @Override
    public final void M() {
    }

    @Override
    public final void H(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}

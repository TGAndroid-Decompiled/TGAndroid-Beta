package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class pm8 implements am9 {
    public final jn8 a;

    public pm8(jn8 jn8Var) {
        this.a = jn8Var;
    }

    @Override
    public final boolean A() {
        ((cwb) this.a.u1).b(false);
        return false;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final void y(View view, pm9 pm9Var, boolean z, boolean z2) {
        r98 r98Var = new r98(this, pm9Var, view, (byte) 10);
        if (!z) {
            this.a.X(r98Var);
        } else {
            r98Var.run();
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

package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class ed8 implements dc9 {
    public final zd8 a;

    public ed8(zd8 zd8Var) {
        this.a = zd8Var;
    }

    @Override
    public final void l(View view, sc9 sc9Var, boolean z, boolean z2) {
        p98 p98Var = new p98(this, sc9Var, view, (byte) 1);
        if (!z) {
            this.a.X(p98Var);
        } else {
            p98Var.run();
        }
    }

    @Override
    public final boolean n() {
        return true;
    }

    @Override
    public final boolean o() {
        ((lkb) this.a.q1).b(false);
        return false;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void t() {
    }

    @Override
    public final void r(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}

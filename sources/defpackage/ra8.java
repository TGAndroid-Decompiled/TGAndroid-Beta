package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class ra8 implements p99 {
    public final nb8 a;

    public ra8(nb8 nb8Var) {
        this.a = nb8Var;
    }

    @Override
    public final void k(View view, ea9 ea9Var, boolean z, boolean z2) {
        th7 th7Var = new th7(this, ea9Var, view, (byte) 29);
        if (!z) {
            this.a.f0(th7Var);
        } else {
            th7Var.run();
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final boolean m() {
        ((xhb) this.a.K1).b(false);
        return false;
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final void r() {
    }

    @Override
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}

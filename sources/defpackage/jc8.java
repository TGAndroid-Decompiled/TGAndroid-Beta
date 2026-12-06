package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class jc8 implements hb9 {
    public final dd8 a;

    public jc8(dd8 dd8Var) {
        this.a = dd8Var;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final void p(View view, wb9 wb9Var, boolean z, boolean z2) {
        ic8 ic8Var = new ic8(this, wb9Var, view, (byte) 0);
        if (!z) {
            this.a.X(ic8Var);
        } else {
            ic8Var.run();
        }
    }

    @Override
    public final boolean r() {
        return true;
    }

    @Override
    public final boolean s() {
        ((ujb) this.a.q1).b(false);
        return false;
    }

    @Override
    public final void z() {
    }

    @Override
    public final void v(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}

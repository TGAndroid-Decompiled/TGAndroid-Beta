package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class sa8 implements q99 {
    public final ob8 a;

    public sa8(ob8 ob8Var) {
        this.a = ob8Var;
    }

    @Override
    public final void k(View view, fa9 fa9Var, boolean z, boolean z2) {
        uh7 uh7Var = new uh7(this, fa9Var, view, (byte) 29);
        if (!z) {
            this.a.f0(uh7Var);
        } else {
            uh7Var.run();
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final boolean m() {
        ((yhb) this.a.K1).b(false);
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

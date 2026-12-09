package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class nd8 implements mc9 {
    public final ie8 a;

    public nd8(ie8 ie8Var) {
        this.a = ie8Var;
    }

    @Override
    public final void m(View view, bd9 bd9Var, boolean z, boolean z2) {
        sj7 sj7Var = new sj7(this, bd9Var, view, (byte) 29);
        if (!z) {
            this.a.X(sj7Var);
        } else {
            sj7Var.run();
        }
    }

    @Override
    public final boolean n() {
        return true;
    }

    @Override
    public final boolean o() {
        ((qkb) this.a.q1).b(false);
        return false;
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final void s() {
    }

    @Override
    public final void r(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}

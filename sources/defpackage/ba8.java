package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class ba8 implements x89 {
    public final xa8 a;

    public ba8(xa8 xa8Var) {
        this.a = xa8Var;
    }

    @Override
    public final void j(View view, m99 m99Var, boolean z, boolean z2) {
        zg7 zg7Var = new zg7(this, m99Var, view, (byte) 28);
        if (!z) {
            this.a.d0(zg7Var);
        } else {
            zg7Var.run();
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean l() {
        ((ehb) this.a.G1).b(false);
        return false;
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final void r() {
    }

    @Override
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}

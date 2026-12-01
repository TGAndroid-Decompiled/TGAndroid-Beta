package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class ca8 implements z89 {
    public final ya8 a;

    public ca8(ya8 ya8Var) {
        this.a = ya8Var;
    }

    @Override
    public final void j(View view, o99 o99Var, boolean z, boolean z2) {
        ah7 ah7Var = new ah7(this, o99Var, view, (byte) 29);
        if (!z) {
            this.a.d0(ah7Var);
        } else {
            ah7Var.run();
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean l() {
        ((fhb) this.a.G1).b(false);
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

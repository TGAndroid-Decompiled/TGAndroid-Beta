package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class db8 implements b99 {
    public final xb8 a;

    public db8(xb8 xb8Var) {
        this.a = xb8Var;
    }

    @Override
    public final boolean C0() {
        ((web) this.a.u1).b(false);
        return false;
    }

    @Override
    public final boolean O1() {
        return false;
    }

    @Override
    public final void o0(View view, p99 p99Var, boolean z, boolean z2) {
        ky7 ky7Var = new ky7(this, p99Var, view, (byte) 12);
        if (!z) {
            this.a.X(ky7Var);
        } else {
            ky7Var.run();
        }
    }

    @Override
    public final boolean p0() {
        return true;
    }

    @Override
    public final void p1() {
    }

    @Override
    public final void o1(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}

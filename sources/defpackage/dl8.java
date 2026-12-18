package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class dl8 implements gk9 {
    public final xl8 a;

    public dl8(xl8 xl8Var) {
        this.a = xl8Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public final boolean E() {
        ((bub) this.a.u1).b(false);
        return false;
    }

    @Override
    public final boolean S() {
        return false;
    }

    @Override
    public final void z(View view, vk9 vk9Var, boolean z, boolean z2) {
        yf8 yf8Var = new yf8(this, vk9Var, view, (byte) 5);
        if (!z) {
            this.a.X(yf8Var);
        } else {
            yf8Var.run();
        }
    }

    @Override
    public final void O() {
    }

    @Override
    public final void K(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}

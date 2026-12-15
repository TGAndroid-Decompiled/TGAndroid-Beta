package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class ke8 implements jd9 {
    public final ff8 a;

    public ke8(ff8 ff8Var) {
        this.a = ff8Var;
    }

    @Override
    public final void m(View view, yd9 yd9Var, boolean z, boolean z2) {
        va8 va8Var = new va8(this, yd9Var, view, (byte) 3);
        if (!z) {
            this.a.X(va8Var);
        } else {
            va8Var.run();
        }
    }

    @Override
    public final boolean n() {
        return true;
    }

    @Override
    public final boolean o() {
        ((hmb) this.a.r1).b(false);
        return false;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void u() {
    }

    @Override
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}

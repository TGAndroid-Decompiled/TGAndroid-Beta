package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class ld8 implements mc9 {
    public final ie8 a;

    public ld8(ie8 ie8Var) {
        this.a = ie8Var;
    }

    @Override
    public final void m(View view, bd9 bd9Var, boolean z, boolean z2) {
        ie8 ie8Var = this.a;
        if (!z) {
            ie8Var.X(new nh7(this, view, bd9Var, z, z2));
        } else {
            dk.X(ie8Var.c2, ie8Var.b1, 1, new hx1(this, z, bd9Var, view));
        }
    }

    @Override
    public final boolean n() {
        return true;
    }

    @Override
    public final boolean o() {
        return this.a.A0();
    }

    @Override
    public final void r(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        ie8 ie8Var = this.a;
        Paint paint = ie8Var.N1;
        dq dqVar = ie8Var.p1;
        float f4 = -f2;
        float f5 = -f3;
        dqVar.j(f4, f5, ie8Var.getMeasuredWidth() + f4, ie8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) dqVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        canvas.drawRect(rectF, (Paint) dqVar.a);
        canvas.drawRect(rectF, paint);
    }

    @Override
    public final void s() {
        ((qkb) this.a.q1).b(false);
    }

    @Override
    public final boolean t() {
        return false;
    }
}

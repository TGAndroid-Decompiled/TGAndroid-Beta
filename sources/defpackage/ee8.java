package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class ee8 implements fd9 {
    public final bf8 a;

    public ee8(bf8 bf8Var) {
        this.a = bf8Var;
    }

    @Override
    public final void m(View view, ud9 ud9Var, boolean z, boolean z2) {
        bf8 bf8Var = this.a;
        if (!z) {
            bf8Var.X(new ki7(this, view, ud9Var, z, z2));
        } else {
            dk.X(bf8Var.d2, bf8Var.c1, 1, new ex1(this, z, ud9Var, view));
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
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        bf8 bf8Var = this.a;
        Paint paint = bf8Var.O1;
        eq eqVar = bf8Var.q1;
        float f4 = -f2;
        float f5 = -f3;
        eqVar.j(f4, f5, bf8Var.getMeasuredWidth() + f4, bf8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) eqVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        canvas.drawRect(rectF, (Paint) eqVar.a);
        canvas.drawRect(rectF, paint);
    }

    @Override
    public final void v() {
        ((xlb) this.a.r1).b(false);
    }

    @Override
    public final boolean x() {
        return false;
    }
}

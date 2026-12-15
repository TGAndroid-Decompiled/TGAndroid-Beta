package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class ke8 implements ld9 {
    public final hf8 a;

    public ke8(hf8 hf8Var) {
        this.a = hf8Var;
    }

    @Override
    public final void m(View view, ae9 ae9Var, boolean z, boolean z2) {
        hf8 hf8Var = this.a;
        if (!z) {
            hf8Var.X(new qi7(this, view, ae9Var, z, z2));
        } else {
            dk.X(hf8Var.d2, hf8Var.c1, 1, new ex1(this, z, ae9Var, view));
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
        hf8 hf8Var = this.a;
        Paint paint = hf8Var.O1;
        eq eqVar = hf8Var.q1;
        float f4 = -f2;
        float f5 = -f3;
        eqVar.j(f4, f5, hf8Var.getMeasuredWidth() + f4, hf8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) eqVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        canvas.drawRect(rectF, (Paint) eqVar.a);
        canvas.drawRect(rectF, paint);
    }

    @Override
    public final void u() {
        ((jmb) this.a.r1).b(false);
    }

    @Override
    public final boolean y() {
        return false;
    }
}

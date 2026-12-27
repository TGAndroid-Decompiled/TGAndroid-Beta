package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class jm8 implements ul9 {
    public final fn8 a;

    public jm8(fn8 fn8Var) {
        this.a = fn8Var;
    }

    @Override
    public final boolean F0() {
        return false;
    }

    @Override
    public final boolean S() {
        return this.a.A0();
    }

    @Override
    public final void o(View view, jm9 jm9Var, boolean z, boolean z2) {
        fn8 fn8Var = this.a;
        if (!z) {
            fn8Var.X(new np7(this, view, jm9Var, z, z2));
        } else {
            dl.X(fn8Var.g2, fn8Var.f1, 1, new ry1(this, z, jm9Var, view));
        }
    }

    @Override
    public final void s0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        fn8 fn8Var = this.a;
        Paint paint = fn8Var.R1;
        dr drVar = fn8Var.t1;
        float f4 = -f2;
        float f5 = -f3;
        drVar.j(f4, f5, fn8Var.getMeasuredWidth() + f4, fn8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) drVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        canvas.drawRect(rectF, (Paint) drVar.a);
        canvas.drawRect(rectF, paint);
    }

    @Override
    public final boolean v() {
        return true;
    }

    @Override
    public final void x0() {
        ((vvb) this.a.u1).b(false);
    }
}

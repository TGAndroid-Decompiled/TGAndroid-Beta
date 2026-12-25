package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class nl8 implements al9 {
    public final jm8 a;

    public nl8(jm8 jm8Var) {
        this.a = jm8Var;
    }

    @Override
    public final boolean A() {
        return this.a.A0();
    }

    @Override
    public final void H(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        jm8 jm8Var = this.a;
        Paint paint = jm8Var.R1;
        fr frVar = jm8Var.t1;
        float f4 = -f2;
        float f5 = -f3;
        frVar.j(f4, f5, jm8Var.getMeasuredWidth() + f4, jm8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) frVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        canvas.drawRect(rectF, (Paint) frVar.a);
        canvas.drawRect(rectF, paint);
    }

    @Override
    public final void M() {
        ((evb) this.a.u1).b(false);
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final void y(View view, pl9 pl9Var, boolean z, boolean z2) {
        jm8 jm8Var = this.a;
        if (!z) {
            jm8Var.X(new fp7(this, view, pl9Var, z, z2));
        } else {
            el.X(jm8Var.g2, jm8Var.f1, 1, new wy1(this, z, pl9Var, view));
        }
    }

    @Override
    public final boolean z() {
        return true;
    }
}

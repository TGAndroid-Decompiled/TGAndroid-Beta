package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class fe8 implements uc9 {
    public final bf8 a;

    public fe8(bf8 bf8Var) {
        this.a = bf8Var;
    }

    @Override
    public final void B(View view, id9 id9Var, boolean z, boolean z2) {
        bf8 bf8Var = this.a;
        if (!z) {
            bf8Var.X(new ki7(this, view, id9Var, z, z2));
        } else {
            qk.X(bf8Var.g2, bf8Var.f1, 1, new xw1(this, z, id9Var, view));
        }
    }

    @Override
    public final boolean J() {
        return true;
    }

    @Override
    public final boolean L() {
        return this.a.A0();
    }

    @Override
    public final void Z(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        bf8 bf8Var = this.a;
        Paint paint = bf8Var.R1;
        qq qqVar = bf8Var.t1;
        float f4 = -f2;
        float f5 = -f3;
        qqVar.l(f4, f5, bf8Var.getMeasuredWidth() + f4, bf8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) qqVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        canvas.drawRect(rectF, (Paint) qqVar.a);
        canvas.drawRect(rectF, paint);
    }

    @Override
    public final void b0() {
        ((hkb) this.a.u1).b(false);
    }

    @Override
    public final boolean n0() {
        return false;
    }
}

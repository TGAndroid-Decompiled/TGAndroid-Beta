package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class aa8 implements z89 {
    public final ya8 a;

    public aa8(ya8 ya8Var) {
        this.a = ya8Var;
    }

    @Override
    public final void j(View view, o99 o99Var, boolean z, boolean z2) {
        ya8 ya8Var = this.a;
        if (!z) {
            ya8Var.d0(new we7(this, view, o99Var, z, z2));
        } else {
            ij.X(ya8Var.s2, ya8Var.r1, 1, new lw1(this, z, o99Var, view));
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean l() {
        return this.a.G0();
    }

    @Override
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        ya8 ya8Var = this.a;
        Paint paint = ya8Var.d2;
        dp dpVar = ya8Var.F1;
        float f4 = -f2;
        float f5 = -f3;
        dpVar.j(f4, f5, ya8Var.getMeasuredWidth() + f4, ya8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) dpVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        canvas.drawRect(rectF, (Paint) dpVar.a);
        canvas.drawRect(rectF, paint);
    }

    @Override
    public final void r() {
        ((fhb) this.a.G1).b(false);
    }

    @Override
    public final boolean t() {
        return false;
    }
}

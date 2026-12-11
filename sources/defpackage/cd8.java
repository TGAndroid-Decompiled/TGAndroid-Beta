package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class cd8 implements dc9 {
    public final zd8 a;

    public cd8(zd8 zd8Var) {
        this.a = zd8Var;
    }

    @Override
    public final void l(View view, sc9 sc9Var, boolean z, boolean z2) {
        zd8 zd8Var = this.a;
        if (!z) {
            zd8Var.X(new nh7(this, view, sc9Var, z, z2));
        } else {
            ck.X(zd8Var.c2, zd8Var.b1, 1, new ex1(this, z, sc9Var, view));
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
        zd8 zd8Var = this.a;
        Paint paint = zd8Var.N1;
        dq dqVar = zd8Var.p1;
        float f4 = -f2;
        float f5 = -f3;
        dqVar.j(f4, f5, zd8Var.getMeasuredWidth() + f4, zd8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) dqVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        canvas.drawRect(rectF, (Paint) dqVar.a);
        canvas.drawRect(rectF, paint);
    }

    @Override
    public final void t() {
        ((lkb) this.a.q1).b(false);
    }

    @Override
    public final boolean y() {
        return false;
    }
}

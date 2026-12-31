package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class bb8 implements b99 {
    public final xb8 a;

    public bb8(xb8 xb8Var) {
        this.a = xb8Var;
    }

    @Override
    public final boolean C0() {
        return this.a.A0();
    }

    @Override
    public final boolean O1() {
        return false;
    }

    @Override
    public final void o0(View view, p99 p99Var, boolean z, boolean z2) {
        xb8 xb8Var = this.a;
        if (!z) {
            xb8Var.X(new jf7(this, view, p99Var, z, z2));
        } else {
            sk.X(xb8Var.g2, xb8Var.f1, 1, new vv1(this, z, p99Var, view));
        }
    }

    @Override
    public final void o1(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        xb8 xb8Var = this.a;
        Paint paint = xb8Var.R1;
        sq sqVar = xb8Var.t1;
        float f4 = -f2;
        float f5 = -f3;
        sqVar.m(f4, f5, xb8Var.getMeasuredWidth() + f4, xb8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) sqVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        canvas.drawRect(rectF, (Paint) sqVar.a);
        canvas.drawRect(rectF, paint);
    }

    @Override
    public final boolean p0() {
        return true;
    }

    @Override
    public final void p1() {
        ((web) this.a.u1).b(false);
    }
}

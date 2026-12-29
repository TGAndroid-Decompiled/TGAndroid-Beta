package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class e78 implements me9 {
    public xn0 a;
    private final Path b = new Path();
    public final xn0 c;
    public final Paint d;
    public final q78 e;

    public e78(q78 q78Var, xn0 xn0Var, Paint paint) {
        this.e = q78Var;
        this.c = xn0Var;
        this.d = paint;
    }

    @Override
    public final void B(View view, af9 af9Var, boolean z, boolean z2) {
        q78 q78Var = this.e;
        zd9 zd9Var = q78Var.G1;
        if (zd9Var == null) {
            return;
        }
        zd9Var.s(af9Var, true);
        q78Var.I0(false);
    }

    @Override
    public final boolean J() {
        return true;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final void a0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint;
        tn0 tn0Var;
        xn0 xn0Var = this.c;
        Paint paint2 = this.d;
        q78 q78Var = this.e;
        if (!z && (tn0Var = q78Var.K1) != null && tn0Var.c()) {
            if (z) {
                xn0Var = this.a;
            }
            this.b.rewind();
            this.b.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            xn0Var.b(canvas, true);
            paint2.setAlpha((int) (i * 0.4f));
            canvas.drawPaint(paint2);
            canvas.restore();
            return;
        }
        if (z) {
            xn0 xn0Var2 = this.a;
            if (xn0Var2 == null) {
                xn0Var2 = new xn0(q78Var.K1, q78Var.F1.getReactionsWindow().c, 0, false);
                this.a = xn0Var2;
            }
            float f4 = -f2;
            float f5 = -f3;
            xn0Var2.e(f4, f5, q78Var.getMeasuredWidth() + f4, q78Var.getMeasuredHeight() + f5);
            paint = this.a.h;
        } else {
            float f6 = -f2;
            float f7 = -f3;
            xn0Var.e(f6, f7, q78Var.getMeasuredWidth() + f6, q78Var.getMeasuredHeight() + f7);
            paint = xn0Var.h;
        }
        paint.setAlpha(i);
        paint2.setAlpha((int) (i * 0.4f));
        canvas.drawRoundRect(rectF, f, f, paint);
        canvas.drawRoundRect(rectF, f, f, paint2);
    }

    @Override
    public final boolean n0() {
        return true;
    }

    @Override
    public final void b0() {
    }
}

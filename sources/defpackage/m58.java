package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class m58 implements uc9 {
    public xn0 a;
    private final Path b = new Path();
    public final xn0 c;
    public final Paint d;
    public final y58 e;

    public m58(y58 y58Var, xn0 xn0Var, Paint paint) {
        this.e = y58Var;
        this.c = xn0Var;
        this.d = paint;
    }

    @Override
    public final void B(View view, id9 id9Var, boolean z, boolean z2) {
        y58 y58Var = this.e;
        hc9 hc9Var = y58Var.G1;
        if (hc9Var == null) {
            return;
        }
        hc9Var.s(id9Var, true);
        y58Var.I0(false);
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
    public final void Z(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint;
        tn0 tn0Var;
        xn0 xn0Var = this.c;
        Paint paint2 = this.d;
        y58 y58Var = this.e;
        if (!z && (tn0Var = y58Var.K1) != null && tn0Var.c()) {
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
                xn0Var2 = new xn0(y58Var.K1, y58Var.F1.getReactionsWindow().c, 0, false);
                this.a = xn0Var2;
            }
            float f4 = -f2;
            float f5 = -f3;
            xn0Var2.e(f4, f5, y58Var.getMeasuredWidth() + f4, y58Var.getMeasuredHeight() + f5);
            paint = this.a.h;
        } else {
            float f6 = -f2;
            float f7 = -f3;
            xn0Var.e(f6, f7, y58Var.getMeasuredWidth() + f6, y58Var.getMeasuredHeight() + f7);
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

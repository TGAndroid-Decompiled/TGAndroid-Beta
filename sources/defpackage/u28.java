package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class u28 implements b99 {
    public rn0 a;
    private final Path b = new Path();
    public final rn0 c;
    public final Paint d;
    public final g38 e;

    public u28(g38 g38Var, rn0 rn0Var, Paint paint) {
        this.e = g38Var;
        this.c = rn0Var;
        this.d = paint;
    }

    @Override
    public final boolean C0() {
        return false;
    }

    @Override
    public final boolean O1() {
        return true;
    }

    @Override
    public final void o0(View view, p99 p99Var, boolean z, boolean z2) {
        g38 g38Var = this.e;
        o89 o89Var = g38Var.G1;
        if (o89Var == null) {
            return;
        }
        o89Var.s(p99Var, true);
        g38Var.I0(false);
    }

    @Override
    public final void o1(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint;
        nn0 nn0Var;
        rn0 rn0Var = this.c;
        Paint paint2 = this.d;
        g38 g38Var = this.e;
        if (!z && (nn0Var = g38Var.K1) != null && nn0Var.c()) {
            if (z) {
                rn0Var = this.a;
            }
            this.b.rewind();
            this.b.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            rn0Var.b(canvas, true);
            paint2.setAlpha((int) (i * 0.4f));
            canvas.drawPaint(paint2);
            canvas.restore();
            return;
        }
        if (z) {
            rn0 rn0Var2 = this.a;
            if (rn0Var2 == null) {
                rn0Var2 = new rn0(g38Var.K1, g38Var.F1.getReactionsWindow().c, 0, false);
                this.a = rn0Var2;
            }
            float f4 = -f2;
            float f5 = -f3;
            rn0Var2.e(f4, f5, g38Var.getMeasuredWidth() + f4, g38Var.getMeasuredHeight() + f5);
            paint = this.a.h;
        } else {
            float f6 = -f2;
            float f7 = -f3;
            rn0Var.e(f6, f7, g38Var.getMeasuredWidth() + f6, g38Var.getMeasuredHeight() + f7);
            paint = rn0Var.h;
        }
        paint.setAlpha(i);
        paint2.setAlpha((int) (i * 0.4f));
        canvas.drawRoundRect(rectF, f, f, paint);
        canvas.drawRoundRect(rectF, f, f, paint2);
    }

    @Override
    public final boolean p0() {
        return true;
    }

    @Override
    public final void p1() {
    }
}

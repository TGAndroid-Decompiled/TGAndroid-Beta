package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class ld8 implements am9 {
    public xo0 a;
    private final Path b = new Path();
    public final xo0 c;
    public final Paint d;
    public final xd8 e;

    public ld8(xd8 xd8Var, xo0 xo0Var, Paint paint) {
        this.e = xd8Var;
        this.c = xo0Var;
        this.d = paint;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void H(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint;
        to0 to0Var;
        xo0 xo0Var = this.c;
        Paint paint2 = this.d;
        xd8 xd8Var = this.e;
        if (!z && (to0Var = xd8Var.K1) != null && to0Var.c()) {
            if (z) {
                xo0Var = this.a;
            }
            this.b.rewind();
            this.b.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            xo0Var.b(canvas, true);
            paint2.setAlpha((int) (i * 0.4f));
            canvas.drawPaint(paint2);
            canvas.restore();
            return;
        }
        if (z) {
            xo0 xo0Var2 = this.a;
            if (xo0Var2 == null) {
                xo0Var2 = new xo0(xd8Var.K1, xd8Var.F1.getReactionsWindow().c, 0, false);
                this.a = xo0Var2;
            }
            float f4 = -f2;
            float f5 = -f3;
            xo0Var2.e(f4, f5, xd8Var.getMeasuredWidth() + f4, xd8Var.getMeasuredHeight() + f5);
            paint = this.a.h;
        } else {
            float f6 = -f2;
            float f7 = -f3;
            xo0Var.e(f6, f7, xd8Var.getMeasuredWidth() + f6, xd8Var.getMeasuredHeight() + f7);
            paint = xo0Var.h;
        }
        paint.setAlpha(i);
        paint2.setAlpha((int) (i * 0.4f));
        canvas.drawRoundRect(rectF, f, f, paint);
        canvas.drawRoundRect(rectF, f, f, paint2);
    }

    @Override
    public final boolean Q() {
        return true;
    }

    @Override
    public final void y(View view, pm9 pm9Var, boolean z, boolean z2) {
        xd8 xd8Var = this.e;
        nl9 nl9Var = xd8Var.G1;
        if (nl9Var == null) {
            return;
        }
        nl9Var.s(pm9Var, true);
        xd8Var.I0(false);
    }

    @Override
    public final boolean z() {
        return true;
    }

    @Override
    public final void M() {
    }
}

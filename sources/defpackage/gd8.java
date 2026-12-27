package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class gd8 implements ul9 {
    public to0 a;
    private final Path b = new Path();
    public final to0 c;
    public final Paint d;
    public final sd8 e;

    public gd8(sd8 sd8Var, to0 to0Var, Paint paint) {
        this.e = sd8Var;
        this.c = to0Var;
        this.d = paint;
    }

    @Override
    public final boolean F0() {
        return true;
    }

    @Override
    public final boolean S() {
        return false;
    }

    @Override
    public final void o(View view, jm9 jm9Var, boolean z, boolean z2) {
        sd8 sd8Var = this.e;
        hl9 hl9Var = sd8Var.G1;
        if (hl9Var == null) {
            return;
        }
        hl9Var.s(jm9Var, true);
        sd8Var.I0(false);
    }

    @Override
    public final void s0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint;
        po0 po0Var;
        to0 to0Var = this.c;
        Paint paint2 = this.d;
        sd8 sd8Var = this.e;
        if (!z && (po0Var = sd8Var.K1) != null && po0Var.c()) {
            if (z) {
                to0Var = this.a;
            }
            this.b.rewind();
            this.b.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            to0Var.b(canvas, true);
            paint2.setAlpha((int) (i * 0.4f));
            canvas.drawPaint(paint2);
            canvas.restore();
            return;
        }
        if (z) {
            to0 to0Var2 = this.a;
            if (to0Var2 == null) {
                to0Var2 = new to0(sd8Var.K1, sd8Var.F1.getReactionsWindow().c, 0, false);
                this.a = to0Var2;
            }
            float f4 = -f2;
            float f5 = -f3;
            to0Var2.e(f4, f5, sd8Var.getMeasuredWidth() + f4, sd8Var.getMeasuredHeight() + f5);
            paint = this.a.h;
        } else {
            float f6 = -f2;
            float f7 = -f3;
            to0Var.e(f6, f7, sd8Var.getMeasuredWidth() + f6, sd8Var.getMeasuredHeight() + f7);
            paint = to0Var.h;
        }
        paint.setAlpha(i);
        paint2.setAlpha((int) (i * 0.4f));
        canvas.drawRoundRect(rectF, f, f, paint);
        canvas.drawRoundRect(rectF, f, f, paint2);
    }

    @Override
    public final boolean v() {
        return true;
    }

    @Override
    public final void x0() {
    }
}

package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class ny7 implements p69 {
    public xl0 a;
    private final Path b = new Path();
    public final xl0 c;
    public final Paint d;
    public final az7 e;

    public ny7(az7 az7Var, xl0 xl0Var, Paint paint) {
        this.e = az7Var;
        this.c = xl0Var;
        this.d = paint;
    }

    @Override
    public final void a(View view, e79 e79Var, boolean z, boolean z2) {
        az7 az7Var = this.e;
        a69 a69Var = az7Var.K1;
        if (a69Var == null) {
            return;
        }
        a69Var.s(e79Var, true);
        az7Var.N0(false);
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint;
        tl0 tl0Var;
        xl0 xl0Var = this.c;
        Paint paint2 = this.d;
        az7 az7Var = this.e;
        if (!z && (tl0Var = az7Var.O1) != null && tl0Var.c()) {
            if (z) {
                xl0Var = this.a;
            }
            this.b.rewind();
            this.b.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            xl0Var.b(canvas, true);
            paint2.setAlpha((int) (i * 0.4f));
            canvas.drawPaint(paint2);
            canvas.restore();
            return;
        }
        if (z) {
            xl0 xl0Var2 = this.a;
            if (xl0Var2 == null) {
                xl0Var2 = new xl0(az7Var.O1, az7Var.J1.getReactionsWindow().c, 0, false);
                this.a = xl0Var2;
            }
            float f4 = -f2;
            float f5 = -f3;
            xl0Var2.e(f4, f5, az7Var.getMeasuredWidth() + f4, az7Var.getMeasuredHeight() + f5);
            paint = this.a.h;
        } else {
            float f6 = -f2;
            float f7 = -f3;
            xl0Var.e(f6, f7, az7Var.getMeasuredWidth() + f6, az7Var.getMeasuredHeight() + f7);
            paint = xl0Var.h;
        }
        paint.setAlpha(i);
        paint2.setAlpha((int) (i * 0.4f));
        canvas.drawRoundRect(rectF, f, f, paint);
        canvas.drawRoundRect(rectF, f, f, paint2);
    }

    @Override
    public final boolean n() {
        return true;
    }

    @Override
    public final void k() {
    }
}

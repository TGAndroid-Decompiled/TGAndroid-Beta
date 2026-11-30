package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class uz7 implements v79 {
    public xl0 a;
    private final Path b = new Path();
    public final xl0 c;
    public final Paint d;
    public final h08 e;

    public uz7(h08 h08Var, xl0 xl0Var, Paint paint) {
        this.e = h08Var;
        this.c = xl0Var;
        this.d = paint;
    }

    @Override
    public final void a(View view, k89 k89Var, boolean z, boolean z2) {
        h08 h08Var = this.e;
        g79 g79Var = h08Var.Q1;
        if (g79Var == null) {
            return;
        }
        g79Var.s(k89Var, true);
        h08Var.N0(false);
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
        h08 h08Var = this.e;
        if (!z && (tl0Var = h08Var.U1) != null && tl0Var.c()) {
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
                xl0Var2 = new xl0(h08Var.U1, h08Var.P1.getReactionsWindow().c, 0, false);
                this.a = xl0Var2;
            }
            float f4 = -f2;
            float f5 = -f3;
            xl0Var2.e(f4, f5, h08Var.getMeasuredWidth() + f4, h08Var.getMeasuredHeight() + f5);
            paint = this.a.h;
        } else {
            float f6 = -f2;
            float f7 = -f3;
            xl0Var.e(f6, f7, h08Var.getMeasuredWidth() + f6, h08Var.getMeasuredHeight() + f7);
            paint = xl0Var.h;
        }
        paint.setAlpha(i);
        paint2.setAlpha((int) (i * 0.4f));
        canvas.drawRoundRect(rectF, f, f, paint);
        canvas.drawRoundRect(rectF, f, f, paint2);
    }

    @Override
    public final boolean q() {
        return true;
    }

    @Override
    public final void n() {
    }
}

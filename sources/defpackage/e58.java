package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class e58 implements id9 {
    public gn0 a;
    private final Path b = new Path();
    public final gn0 c;
    public final Paint d;
    public final r58 e;

    public e58(r58 r58Var, gn0 gn0Var, Paint paint) {
        this.e = r58Var;
        this.c = gn0Var;
        this.d = paint;
    }

    @Override
    public final void m(View view, xd9 xd9Var, boolean z, boolean z2) {
        r58 r58Var = this.e;
        uc9 uc9Var = r58Var.B1;
        if (uc9Var == null) {
            return;
        }
        uc9Var.s(xd9Var, true);
        r58Var.I0(false);
    }

    @Override
    public final boolean n() {
        return true;
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint;
        cn0 cn0Var;
        gn0 gn0Var = this.c;
        Paint paint2 = this.d;
        r58 r58Var = this.e;
        if (!z && (cn0Var = r58Var.F1) != null && cn0Var.c()) {
            if (z) {
                gn0Var = this.a;
            }
            this.b.rewind();
            this.b.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            gn0Var.b(canvas, true);
            paint2.setAlpha((int) (i * 0.4f));
            canvas.drawPaint(paint2);
            canvas.restore();
            return;
        }
        if (z) {
            gn0 gn0Var2 = this.a;
            if (gn0Var2 == null) {
                gn0Var2 = new gn0(r58Var.F1, r58Var.A1.getReactionsWindow().c, 0, false);
                this.a = gn0Var2;
            }
            float f4 = -f2;
            float f5 = -f3;
            gn0Var2.e(f4, f5, r58Var.getMeasuredWidth() + f4, r58Var.getMeasuredHeight() + f5);
            paint = this.a.h;
        } else {
            float f6 = -f2;
            float f7 = -f3;
            gn0Var.e(f6, f7, r58Var.getMeasuredWidth() + f6, r58Var.getMeasuredHeight() + f7);
            paint = gn0Var.h;
        }
        paint.setAlpha(i);
        paint2.setAlpha((int) (i * 0.4f));
        canvas.drawRoundRect(rectF, f, f, paint);
        canvas.drawRoundRect(rectF, f, f, paint2);
    }

    @Override
    public final boolean y() {
        return true;
    }

    @Override
    public final void u() {
    }
}

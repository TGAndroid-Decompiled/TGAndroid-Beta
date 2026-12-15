package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class f58 implements jd9 {
    public gn0 a;
    private final Path b = new Path();
    public final gn0 c;
    public final Paint d;
    public final s58 e;

    public f58(s58 s58Var, gn0 gn0Var, Paint paint) {
        this.e = s58Var;
        this.c = gn0Var;
        this.d = paint;
    }

    @Override
    public final void m(View view, yd9 yd9Var, boolean z, boolean z2) {
        s58 s58Var = this.e;
        vc9 vc9Var = s58Var.B1;
        if (vc9Var == null) {
            return;
        }
        vc9Var.s(yd9Var, true);
        s58Var.I0(false);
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
        s58 s58Var = this.e;
        if (!z && (cn0Var = s58Var.F1) != null && cn0Var.c()) {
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
                gn0Var2 = new gn0(s58Var.F1, s58Var.A1.getReactionsWindow().c, 0, false);
                this.a = gn0Var2;
            }
            float f4 = -f2;
            float f5 = -f3;
            gn0Var2.e(f4, f5, s58Var.getMeasuredWidth() + f4, s58Var.getMeasuredHeight() + f5);
            paint = this.a.h;
        } else {
            float f6 = -f2;
            float f7 = -f3;
            gn0Var.e(f6, f7, s58Var.getMeasuredWidth() + f6, s58Var.getMeasuredHeight() + f7);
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

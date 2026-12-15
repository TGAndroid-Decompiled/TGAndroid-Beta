package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class b58 implements fd9 {
    public gn0 a;
    private final Path b = new Path();
    public final gn0 c;
    public final Paint d;
    public final o58 e;

    public b58(o58 o58Var, gn0 gn0Var, Paint paint) {
        this.e = o58Var;
        this.c = gn0Var;
        this.d = paint;
    }

    @Override
    public final void m(View view, ud9 ud9Var, boolean z, boolean z2) {
        o58 o58Var = this.e;
        rc9 rc9Var = o58Var.B1;
        if (rc9Var == null) {
            return;
        }
        rc9Var.s(ud9Var, true);
        o58Var.I0(false);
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
        o58 o58Var = this.e;
        if (!z && (cn0Var = o58Var.F1) != null && cn0Var.c()) {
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
                gn0Var2 = new gn0(o58Var.F1, o58Var.A1.getReactionsWindow().c, 0, false);
                this.a = gn0Var2;
            }
            float f4 = -f2;
            float f5 = -f3;
            gn0Var2.e(f4, f5, o58Var.getMeasuredWidth() + f4, o58Var.getMeasuredHeight() + f5);
            paint = this.a.h;
        } else {
            float f6 = -f2;
            float f7 = -f3;
            gn0Var.e(f6, f7, o58Var.getMeasuredWidth() + f6, o58Var.getMeasuredHeight() + f7);
            paint = gn0Var.h;
        }
        paint.setAlpha(i);
        paint2.setAlpha((int) (i * 0.4f));
        canvas.drawRoundRect(rectF, f, f, paint);
        canvas.drawRoundRect(rectF, f, f, paint2);
    }

    @Override
    public final boolean x() {
        return true;
    }

    @Override
    public final void v() {
    }
}

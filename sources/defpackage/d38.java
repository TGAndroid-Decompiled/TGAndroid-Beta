package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class d38 implements hb9 {
    public an0 a;
    private final Path b = new Path();
    public final an0 c;
    public final Paint d;
    public final q38 e;

    public d38(q38 q38Var, an0 an0Var, Paint paint) {
        this.e = q38Var;
        this.c = an0Var;
        this.d = paint;
    }

    @Override
    public final boolean E() {
        return true;
    }

    @Override
    public final void p(View view, wb9 wb9Var, boolean z, boolean z2) {
        q38 q38Var = this.e;
        ta9 ta9Var = q38Var.A1;
        if (ta9Var == null) {
            return;
        }
        ta9Var.s(wb9Var, true);
        q38Var.I0(false);
    }

    @Override
    public final boolean r() {
        return true;
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final void v(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint;
        wm0 wm0Var;
        an0 an0Var = this.c;
        Paint paint2 = this.d;
        q38 q38Var = this.e;
        if (!z && (wm0Var = q38Var.E1) != null && wm0Var.c()) {
            if (z) {
                an0Var = this.a;
            }
            this.b.rewind();
            this.b.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            an0Var.b(canvas, true);
            paint2.setAlpha((int) (i * 0.4f));
            canvas.drawPaint(paint2);
            canvas.restore();
            return;
        }
        if (z) {
            an0 an0Var2 = this.a;
            if (an0Var2 == null) {
                an0Var2 = new an0(q38Var.E1, q38Var.z1.getReactionsWindow().c, 0, false);
                this.a = an0Var2;
            }
            float f4 = -f2;
            float f5 = -f3;
            an0Var2.e(f4, f5, q38Var.getMeasuredWidth() + f4, q38Var.getMeasuredHeight() + f5);
            paint = this.a.h;
        } else {
            float f6 = -f2;
            float f7 = -f3;
            an0Var.e(f6, f7, q38Var.getMeasuredWidth() + f6, q38Var.getMeasuredHeight() + f7);
            paint = an0Var.h;
        }
        paint.setAlpha(i);
        paint2.setAlpha((int) (i * 0.4f));
        canvas.drawRoundRect(rectF, f, f, paint);
        canvas.drawRoundRect(rectF, f, f, paint2);
    }

    @Override
    public final void z() {
    }
}

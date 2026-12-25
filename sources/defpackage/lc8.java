package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class lc8 implements al9 {
    public wo0 a;
    private final Path b = new Path();
    public final wo0 c;
    public final Paint d;
    public final xc8 e;

    public lc8(xc8 xc8Var, wo0 wo0Var, Paint paint) {
        this.e = xc8Var;
        this.c = wo0Var;
        this.d = paint;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void H(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint;
        so0 so0Var;
        wo0 wo0Var = this.c;
        Paint paint2 = this.d;
        xc8 xc8Var = this.e;
        if (!z && (so0Var = xc8Var.K1) != null && so0Var.c()) {
            if (z) {
                wo0Var = this.a;
            }
            this.b.rewind();
            this.b.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            wo0Var.b(canvas, true);
            paint2.setAlpha((int) (i * 0.4f));
            canvas.drawPaint(paint2);
            canvas.restore();
            return;
        }
        if (z) {
            wo0 wo0Var2 = this.a;
            if (wo0Var2 == null) {
                wo0Var2 = new wo0(xc8Var.K1, xc8Var.F1.getReactionsWindow().c, 0, false);
                this.a = wo0Var2;
            }
            float f4 = -f2;
            float f5 = -f3;
            wo0Var2.e(f4, f5, xc8Var.getMeasuredWidth() + f4, xc8Var.getMeasuredHeight() + f5);
            paint = this.a.h;
        } else {
            float f6 = -f2;
            float f7 = -f3;
            wo0Var.e(f6, f7, xc8Var.getMeasuredWidth() + f6, xc8Var.getMeasuredHeight() + f7);
            paint = wo0Var.h;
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
    public final void y(View view, pl9 pl9Var, boolean z, boolean z2) {
        xc8 xc8Var = this.e;
        nk9 nk9Var = xc8Var.G1;
        if (nk9Var == null) {
            return;
        }
        nk9Var.s(pl9Var, true);
        xc8Var.I0(false);
    }

    @Override
    public final boolean z() {
        return true;
    }

    @Override
    public final void M() {
    }
}

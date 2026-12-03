package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class p18 implements r99 {
    public vm0 a;
    private final Path b = new Path();
    public final vm0 c;
    public final Paint d;
    public final c28 e;

    public p18(c28 c28Var, vm0 vm0Var, Paint paint) {
        this.e = c28Var;
        this.c = vm0Var;
        this.d = paint;
    }

    @Override
    public final void k(View view, ga9 ga9Var, boolean z, boolean z2) {
        c28 c28Var = this.e;
        c99 c99Var = c28Var.U1;
        if (c99Var == null) {
            return;
        }
        c99Var.s(ga9Var, true);
        c28Var.P0(false);
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint;
        rm0 rm0Var;
        vm0 vm0Var = this.c;
        Paint paint2 = this.d;
        c28 c28Var = this.e;
        if (!z && (rm0Var = c28Var.Y1) != null && rm0Var.c()) {
            if (z) {
                vm0Var = this.a;
            }
            this.b.rewind();
            this.b.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            vm0Var.b(canvas, true);
            paint2.setAlpha((int) (i * 0.4f));
            canvas.drawPaint(paint2);
            canvas.restore();
            return;
        }
        if (z) {
            vm0 vm0Var2 = this.a;
            if (vm0Var2 == null) {
                vm0Var2 = new vm0(c28Var.Y1, c28Var.T1.getReactionsWindow().c, 0, false);
                this.a = vm0Var2;
            }
            float f4 = -f2;
            float f5 = -f3;
            vm0Var2.e(f4, f5, c28Var.getMeasuredWidth() + f4, c28Var.getMeasuredHeight() + f5);
            paint = this.a.h;
        } else {
            float f6 = -f2;
            float f7 = -f3;
            vm0Var.e(f6, f7, c28Var.getMeasuredWidth() + f6, c28Var.getMeasuredHeight() + f7);
            paint = vm0Var.h;
        }
        paint.setAlpha(i);
        paint2.setAlpha((int) (i * 0.4f));
        canvas.drawRoundRect(rectF, f, f, paint);
        canvas.drawRoundRect(rectF, f, f, paint2);
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final void r() {
    }
}

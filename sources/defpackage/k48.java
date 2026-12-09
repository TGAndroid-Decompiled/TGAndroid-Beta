package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class k48 implements mc9 {
    public fn0 a;
    private final Path b = new Path();
    public final fn0 c;
    public final Paint d;
    public final y48 e;

    public k48(y48 y48Var, fn0 fn0Var, Paint paint) {
        this.e = y48Var;
        this.c = fn0Var;
        this.d = paint;
    }

    @Override
    public final void m(View view, bd9 bd9Var, boolean z, boolean z2) {
        y48 y48Var = this.e;
        zb9 zb9Var = y48Var.A1;
        if (zb9Var == null) {
            return;
        }
        zb9Var.s(bd9Var, true);
        y48Var.I0(false);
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
    public final void r(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint;
        bn0 bn0Var;
        fn0 fn0Var = this.c;
        Paint paint2 = this.d;
        y48 y48Var = this.e;
        if (!z && (bn0Var = y48Var.E1) != null && bn0Var.c()) {
            if (z) {
                fn0Var = this.a;
            }
            this.b.rewind();
            this.b.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            fn0Var.b(canvas, true);
            paint2.setAlpha((int) (i * 0.4f));
            canvas.drawPaint(paint2);
            canvas.restore();
            return;
        }
        if (z) {
            fn0 fn0Var2 = this.a;
            if (fn0Var2 == null) {
                fn0Var2 = new fn0(y48Var.E1, y48Var.z1.getReactionsWindow().c, 0, false);
                this.a = fn0Var2;
            }
            float f4 = -f2;
            float f5 = -f3;
            fn0Var2.e(f4, f5, y48Var.getMeasuredWidth() + f4, y48Var.getMeasuredHeight() + f5);
            paint = this.a.h;
        } else {
            float f6 = -f2;
            float f7 = -f3;
            fn0Var.e(f6, f7, y48Var.getMeasuredWidth() + f6, y48Var.getMeasuredHeight() + f7);
            paint = fn0Var.h;
        }
        paint.setAlpha(i);
        paint2.setAlpha((int) (i * 0.4f));
        canvas.drawRoundRect(rectF, f, f, paint);
        canvas.drawRoundRect(rectF, f, f, paint2);
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final void s() {
    }
}

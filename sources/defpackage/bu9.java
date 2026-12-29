package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
public final class bu9 extends tt9 {
    public final Paint c0;

    public bu9(xu9 xu9Var, Rect rect, int i) {
        super(xu9Var, rect, i);
        this.c0 = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return nm.M(12.0f) + rect.top + rect.bottom;
    }

    @Override
    public final int L() {
        return nm.M(32.0f);
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        xu9 xu9Var = this.a;
        int i2 = xu9Var.C;
        int i3 = xu9Var.S;
        int i4 = i2 + i3 + xu9Var.T;
        Rect rect = this.b;
        int i5 = rect.left;
        int i6 = (i4 - i5) - rect.right;
        int i7 = i6 / 2;
        float f = (((i6 - i7) / 2.0f) - i3) + i5;
        float M = (nm.M(12.0f) - nm.M(1.0f)) / 2.0f;
        if (xu9Var.D()) {
            i = yle.fl;
        } else {
            i = yle.el;
        }
        int u0 = yle.u0(i, xu9Var.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        RectF rectF = nm.P;
        rectF.set(f, M, i7 + f, nm.M(1.0f) + M);
        canvas.drawRoundRect(rectF, nm.M(0.5f), nm.M(0.5f), paint);
    }
}

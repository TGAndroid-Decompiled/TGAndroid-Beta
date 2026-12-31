package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
public final class jo9 extends bo9 {
    public final Paint c0;

    public jo9(fp9 fp9Var, Rect rect, int i) {
        super(fp9Var, rect, i);
        this.c0 = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return pm.M(12.0f) + rect.top + rect.bottom;
    }

    @Override
    public final int L() {
        return pm.M(32.0f);
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        fp9 fp9Var = this.a;
        int i2 = fp9Var.C;
        int i3 = fp9Var.S;
        int i4 = i2 + i3 + fp9Var.T;
        Rect rect = this.b;
        int i5 = rect.left;
        int i6 = (i4 - i5) - rect.right;
        int i7 = i6 / 2;
        float f = (((i6 - i7) / 2.0f) - i3) + i5;
        float M = (pm.M(12.0f) - pm.M(1.0f)) / 2.0f;
        if (fp9Var.D()) {
            i = ave.fl;
        } else {
            i = ave.el;
        }
        int u0 = ave.u0(i, fp9Var.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        RectF rectF = pm.P;
        rectF.set(f, M, i7 + f, pm.M(1.0f) + M);
        canvas.drawRoundRect(rectF, pm.M(0.5f), pm.M(0.5f), paint);
    }
}

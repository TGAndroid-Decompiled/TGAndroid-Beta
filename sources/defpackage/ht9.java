package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
public final class ht9 extends zs9 {
    public final Paint Z;

    public ht9(du9 du9Var, Rect rect, int i) {
        super(du9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return bm.M(12.0f) + rect.top + rect.bottom;
    }

    @Override
    public final int L() {
        return bm.M(32.0f);
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        du9 du9Var = this.a;
        int i2 = du9Var.C;
        int i3 = du9Var.S;
        int i4 = i2 + i3 + du9Var.T;
        Rect rect = this.b;
        int i5 = rect.left;
        int i6 = (i4 - i5) - rect.right;
        int i7 = i6 / 2;
        float f = (((i6 - i7) / 2.0f) - i3) + i5;
        float M = (bm.M(12.0f) - bm.M(1.0f)) / 2.0f;
        if (du9Var.D()) {
            i = eyb.fl;
        } else {
            i = eyb.el;
        }
        int u0 = eyb.u0(i, du9Var.D);
        Paint paint = this.Z;
        paint.setColor(u0);
        RectF rectF = bm.P;
        rectF.set(f, M, i7 + f, bm.M(1.0f) + M);
        canvas.drawRoundRect(rectF, bm.M(0.5f), bm.M(0.5f), paint);
    }
}

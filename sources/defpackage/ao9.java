package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
public final class ao9 extends sn9 {
    public final Paint Z;

    public ao9(wo9 wo9Var, Rect rect, int i) {
        super(wo9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return hl.M(12.0f) + rect.top + rect.bottom;
    }

    @Override
    public final int L() {
        return hl.M(32.0f);
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        wo9 wo9Var = this.a;
        int i2 = wo9Var.C;
        int i3 = wo9Var.S;
        int i4 = i2 + i3 + wo9Var.T;
        Rect rect = this.b;
        int i5 = rect.left;
        int i6 = (i4 - i5) - rect.right;
        int i7 = i6 / 2;
        float f = (((i6 - i7) / 2.0f) - i3) + i5;
        float M = (hl.M(12.0f) - hl.M(1.0f)) / 2.0f;
        if (wo9Var.D()) {
            i = xrb.nl;
        } else {
            i = xrb.ml;
        }
        int v0 = xrb.v0(i, wo9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        RectF rectF = hl.P;
        rectF.set(f, M, i7 + f, hl.M(1.0f) + M);
        canvas.drawRoundRect(rectF, hl.M(0.5f), hl.M(0.5f), paint);
    }
}

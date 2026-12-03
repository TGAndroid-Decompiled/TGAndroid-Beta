package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
public final class up9 extends mp9 {
    public final Paint Z;

    public up9(qq9 qq9Var, Rect rect, int i) {
        super(qq9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return ol.M(12.0f) + rect.top + rect.bottom;
    }

    @Override
    public final int L() {
        return ol.M(32.0f);
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        qq9 qq9Var = this.a;
        int i2 = qq9Var.C;
        int i3 = qq9Var.S;
        int i4 = i2 + i3 + qq9Var.T;
        Rect rect = this.b;
        int i5 = rect.left;
        int i6 = (i4 - i5) - rect.right;
        int i7 = i6 / 2;
        float f = (((i6 - i7) / 2.0f) - i3) + i5;
        float M = (ol.M(12.0f) - ol.M(1.0f)) / 2.0f;
        if (qq9Var.D()) {
            i = wtb.nl;
        } else {
            i = wtb.ml;
        }
        int v0 = wtb.v0(i, qq9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        RectF rectF = ol.P;
        rectF.set(f, M, i7 + f, ol.M(1.0f) + M);
        canvas.drawRoundRect(rectF, ol.M(0.5f), ol.M(0.5f), paint);
    }
}

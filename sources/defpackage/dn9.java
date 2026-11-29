package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
public final class dn9 extends vm9 {
    public final Paint X;

    public dn9(zn9 zn9Var, Rect rect, int i) {
        super(zn9Var, rect, i);
        this.X = new Paint(1);
    }

    @Override
    public final int H() {
        Rect rect = this.b;
        return hm.L(12.0f) + rect.top + rect.bottom;
    }

    @Override
    public final int J() {
        return hm.L(32.0f);
    }

    @Override
    public final void V(Canvas canvas) {
        int i;
        zn9 zn9Var = this.a;
        int i2 = zn9Var.C;
        int i3 = zn9Var.S;
        int i4 = i2 + i3 + zn9Var.T;
        Rect rect = this.b;
        int i5 = rect.left;
        int i6 = (i4 - i5) - rect.right;
        int i7 = i6 / 2;
        float f = (((i6 - i7) / 2.0f) - i3) + i5;
        float L = (hm.L(12.0f) - hm.L(1.0f)) / 2.0f;
        if (zn9Var.D()) {
            i = brb.nl;
        } else {
            i = brb.ml;
        }
        int v0 = brb.v0(i, zn9Var.D);
        Paint paint = this.X;
        paint.setColor(v0);
        RectF rectF = hm.P;
        rectF.set(f, L, i7 + f, hm.L(1.0f) + L);
        canvas.drawRoundRect(rectF, hm.L(0.5f), hm.L(0.5f), paint);
    }
}

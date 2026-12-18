package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
public final class g0a extends yz9 {
    public final Paint c0;

    public g0a(d1a d1aVar, Rect rect, int i) {
        super(d1aVar, rect, i);
        this.c0 = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return cm.M(12.0f) + rect.top + rect.bottom;
    }

    @Override
    public final int L() {
        return cm.M(32.0f);
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        d1a d1aVar = this.a;
        int i2 = d1aVar.C;
        int i3 = d1aVar.S;
        int i4 = i2 + i3 + d1aVar.T;
        Rect rect = this.b;
        int i5 = rect.left;
        int i6 = (i4 - i5) - rect.right;
        int i7 = i6 / 2;
        float f = (((i6 - i7) / 2.0f) - i3) + i5;
        float M = (cm.M(12.0f) - cm.M(1.0f)) / 2.0f;
        if (d1aVar.D()) {
            i = j6c.fl;
        } else {
            i = j6c.el;
        }
        int u0 = j6c.u0(i, d1aVar.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        RectF rectF = cm.P;
        rectF.set(f, M, i7 + f, cm.M(1.0f) + M);
        canvas.drawRoundRect(rectF, cm.M(0.5f), cm.M(0.5f), paint);
    }
}

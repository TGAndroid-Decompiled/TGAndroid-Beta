package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
public final class q1a extends i1a {
    public final Paint c0;

    public q1a(m2a m2aVar, Rect rect, int i) {
        super(m2aVar, rect, i);
        this.c0 = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return an.M(12.0f) + rect.top + rect.bottom;
    }

    @Override
    public final int L() {
        return an.M(32.0f);
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        m2a m2aVar = this.a;
        int i2 = m2aVar.C;
        int i3 = m2aVar.S;
        int i4 = i2 + i3 + m2aVar.T;
        Rect rect = this.b;
        int i5 = rect.left;
        int i6 = (i4 - i5) - rect.right;
        int i7 = i6 / 2;
        float f = (((i6 - i7) / 2.0f) - i3) + i5;
        float M = (an.M(12.0f) - an.M(1.0f)) / 2.0f;
        if (m2aVar.D()) {
            i = ord.fl;
        } else {
            i = ord.el;
        }
        int u0 = ord.u0(i, m2aVar.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        RectF rectF = an.P;
        rectF.set(f, M, i7 + f, an.M(1.0f) + M);
        canvas.drawRoundRect(rectF, an.M(0.5f), an.M(0.5f), paint);
    }
}

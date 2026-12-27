package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class p1a extends i1a {
    public final Paint c0;

    public p1a(m2a m2aVar, Rect rect, int i) {
        super(m2aVar, rect, i);
        this.c0 = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return de9.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return an.M(32.0f) + rect.left + rect.right;
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        float f;
        m2a m2aVar = this.a;
        if (m2aVar.D()) {
            i = ord.pl;
        } else {
            i = ord.ol;
        }
        int u0 = ord.u0(i, m2aVar.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        float f2 = -m2aVar.S;
        int i3 = m2aVar.C + m2aVar.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (m2aVar.s) {
            if (this.X) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.W) {
                f4 = 1.0f;
            }
            f4 = an.V1(f, f4, m2aVar.t);
        } else if (this.W) {
            f4 = 1.0f;
        }
        o1a o1aVar = this.R;
        if (o1aVar != null) {
            i2 = o1aVar.b.bottom;
        } else {
            i2 = 0;
        }
        float V1 = an.V1((-1.0f) - i2, an.M(6.0f), f4);
        canvas.drawRect(f2, V1, f3, V1 + 1.0f, paint);
    }
}

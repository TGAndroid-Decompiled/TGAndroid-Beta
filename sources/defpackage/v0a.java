package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class v0a extends o0a {
    public final Paint c0;

    public v0a(s1a s1aVar, Rect rect, int i) {
        super(s1aVar, rect, i);
        this.c0 = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return hd9.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return cn.M(32.0f) + rect.left + rect.right;
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        float f;
        s1a s1aVar = this.a;
        if (s1aVar.D()) {
            i = d7c.pl;
        } else {
            i = d7c.ol;
        }
        int u0 = d7c.u0(i, s1aVar.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        float f2 = -s1aVar.S;
        int i3 = s1aVar.C + s1aVar.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (s1aVar.s) {
            if (this.X) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.W) {
                f4 = 1.0f;
            }
            f4 = cn.V1(f, f4, s1aVar.t);
        } else if (this.W) {
            f4 = 1.0f;
        }
        u0a u0aVar = this.R;
        if (u0aVar != null) {
            i2 = u0aVar.b.bottom;
        } else {
            i2 = 0;
        }
        float V1 = cn.V1((-1.0f) - i2, cn.M(6.0f), f4);
        canvas.drawRect(f2, V1, f3, V1 + 1.0f, paint);
    }
}

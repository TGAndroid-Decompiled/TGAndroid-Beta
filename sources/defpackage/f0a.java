package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class f0a extends yz9 {
    public final Paint c0;

    public f0a(d1a d1aVar, Rect rect, int i) {
        super(d1aVar, rect, i);
        this.c0 = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return le9.w(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return cm.M(32.0f) + rect.left + rect.right;
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        float f;
        d1a d1aVar = this.a;
        if (d1aVar.D()) {
            i = j6c.pl;
        } else {
            i = j6c.ol;
        }
        int u0 = j6c.u0(i, d1aVar.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        float f2 = -d1aVar.S;
        int i3 = d1aVar.C + d1aVar.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (d1aVar.s) {
            if (this.X) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.W) {
                f4 = 1.0f;
            }
            f4 = cm.U1(f, f4, d1aVar.t);
        } else if (this.W) {
            f4 = 1.0f;
        }
        e0a e0aVar = this.R;
        if (e0aVar != null) {
            i2 = e0aVar.b.bottom;
        } else {
            i2 = 0;
        }
        float U1 = cm.U1((-1.0f) - i2, cm.M(6.0f), f4);
        canvas.drawRect(f2, U1, f3, U1 + 1.0f, paint);
    }
}

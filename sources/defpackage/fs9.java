package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
public final class fs9 extends xr9 {
    public final Paint Z;

    public fs9(bt9 bt9Var, Rect rect, int i) {
        super(bt9Var, rect, i);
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
        bt9 bt9Var = this.a;
        int i2 = bt9Var.C;
        int i3 = bt9Var.S;
        int i4 = i2 + i3 + bt9Var.T;
        Rect rect = this.b;
        int i5 = rect.left;
        int i6 = (i4 - i5) - rect.right;
        int i7 = i6 / 2;
        float f = (((i6 - i7) / 2.0f) - i3) + i5;
        float M = (bm.M(12.0f) - bm.M(1.0f)) / 2.0f;
        if (bt9Var.D()) {
            i = nwb.ll;
        } else {
            i = nwb.kl;
        }
        int w0 = nwb.w0(i, bt9Var.D);
        Paint paint = this.Z;
        paint.setColor(w0);
        RectF rectF = bm.P;
        rectF.set(f, M, i7 + f, bm.M(1.0f) + M);
        canvas.drawRoundRect(rectF, bm.M(0.5f), bm.M(0.5f), paint);
    }
}

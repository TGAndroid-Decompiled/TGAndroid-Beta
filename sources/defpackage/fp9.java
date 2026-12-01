package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
public final class fp9 extends xo9 {
    public final Paint Z;

    public fp9(bq9 bq9Var, Rect rect, int i) {
        super(bq9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return gl.M(12.0f) + rect.top + rect.bottom;
    }

    @Override
    public final int L() {
        return gl.M(32.0f);
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        bq9 bq9Var = this.a;
        int i2 = bq9Var.C;
        int i3 = bq9Var.S;
        int i4 = i2 + i3 + bq9Var.T;
        Rect rect = this.b;
        int i5 = rect.left;
        int i6 = (i4 - i5) - rect.right;
        int i7 = i6 / 2;
        float f = (((i6 - i7) / 2.0f) - i3) + i5;
        float M = (gl.M(12.0f) - gl.M(1.0f)) / 2.0f;
        if (bq9Var.D()) {
            i = etb.nl;
        } else {
            i = etb.ml;
        }
        int v0 = etb.v0(i, bq9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        RectF rectF = gl.P;
        rectF.set(f, M, i7 + f, gl.M(1.0f) + M);
        canvas.drawRoundRect(rectF, gl.M(0.5f), gl.M(0.5f), paint);
    }
}

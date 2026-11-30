package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
public final class tm9 extends lm9 {
    public final Paint X;

    public tm9(pn9 pn9Var, Rect rect, int i) {
        super(pn9Var, rect, i);
        this.X = new Paint(1);
    }

    @Override
    public final int H() {
        Rect rect = this.b;
        return gl.M(12.0f) + rect.top + rect.bottom;
    }

    @Override
    public final int J() {
        return gl.M(32.0f);
    }

    @Override
    public final void V(Canvas canvas) {
        int i;
        pn9 pn9Var = this.a;
        int i2 = pn9Var.C;
        int i3 = pn9Var.S;
        int i4 = i2 + i3 + pn9Var.T;
        Rect rect = this.b;
        int i5 = rect.left;
        int i6 = (i4 - i5) - rect.right;
        int i7 = i6 / 2;
        float f = (((i6 - i7) / 2.0f) - i3) + i5;
        float M = (gl.M(12.0f) - gl.M(1.0f)) / 2.0f;
        if (pn9Var.D()) {
            i = pqb.nl;
        } else {
            i = pqb.ml;
        }
        int v0 = pqb.v0(i, pn9Var.D);
        Paint paint = this.X;
        paint.setColor(v0);
        RectF rectF = gl.P;
        rectF.set(f, M, i7 + f, gl.M(1.0f) + M);
        canvas.drawRoundRect(rectF, gl.M(0.5f), gl.M(0.5f), paint);
    }
}

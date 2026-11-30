package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class sm9 extends lm9 {
    public final Paint X;

    public sm9(pn9 pn9Var, Rect rect, int i) {
        super(pn9Var, rect, i);
        this.X = new Paint(1);
    }

    @Override
    public final int H() {
        Rect rect = this.b;
        return ck9.w(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return gl.M(32.0f) + rect.left + rect.right;
    }

    @Override
    public final void V(Canvas canvas) {
        int i;
        int i2;
        float f;
        pn9 pn9Var = this.a;
        if (pn9Var.D()) {
            i = pqb.xl;
        } else {
            i = pqb.wl;
        }
        int v0 = pqb.v0(i, pn9Var.D);
        Paint paint = this.X;
        paint.setColor(v0);
        float f2 = -pn9Var.S;
        int i3 = pn9Var.C + pn9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (pn9Var.s) {
            if (this.S) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.R) {
                f4 = 1.0f;
            }
            f4 = gl.S1(f, f4, pn9Var.t);
        } else if (this.R) {
            f4 = 1.0f;
        }
        rm9 rm9Var = this.M;
        if (rm9Var != null) {
            i2 = rm9Var.b.bottom;
        } else {
            i2 = 0;
        }
        float S1 = gl.S1((-1.0f) - i2, gl.M(6.0f), f4);
        canvas.drawRect(f2, S1, f3, S1 + 1.0f, paint);
    }
}

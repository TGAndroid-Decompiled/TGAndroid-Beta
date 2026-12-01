package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class ep9 extends xo9 {
    public final Paint Z;

    public ep9(bq9 bq9Var, Rect rect, int i) {
        super(bq9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return nm9.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return gl.M(32.0f) + rect.left + rect.right;
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        float f;
        bq9 bq9Var = this.a;
        if (bq9Var.D()) {
            i = etb.xl;
        } else {
            i = etb.wl;
        }
        int v0 = etb.v0(i, bq9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        float f2 = -bq9Var.S;
        int i3 = bq9Var.C + bq9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (bq9Var.s) {
            if (this.U) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.T) {
                f4 = 1.0f;
            }
            f4 = gl.S1(f, f4, bq9Var.t);
        } else if (this.T) {
            f4 = 1.0f;
        }
        dp9 dp9Var = this.O;
        if (dp9Var != null) {
            i2 = dp9Var.b.bottom;
        } else {
            i2 = 0;
        }
        float S1 = gl.S1((-1.0f) - i2, gl.M(6.0f), f4);
        canvas.drawRect(f2, S1, f3, S1 + 1.0f, paint);
    }
}

package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class cp9 extends vo9 {
    public final Paint Z;

    public cp9(zp9 zp9Var, Rect rect, int i) {
        super(zp9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return mm9.v(6.0f, rect.top, 1) + rect.bottom;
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
        zp9 zp9Var = this.a;
        if (zp9Var.D()) {
            i = ctb.xl;
        } else {
            i = ctb.wl;
        }
        int v0 = ctb.v0(i, zp9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        float f2 = -zp9Var.S;
        int i3 = zp9Var.C + zp9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (zp9Var.s) {
            if (this.U) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.T) {
                f4 = 1.0f;
            }
            f4 = gl.S1(f, f4, zp9Var.t);
        } else if (this.T) {
            f4 = 1.0f;
        }
        bp9 bp9Var = this.O;
        if (bp9Var != null) {
            i2 = bp9Var.b.bottom;
        } else {
            i2 = 0;
        }
        float S1 = gl.S1((-1.0f) - i2, gl.M(6.0f), f4);
        canvas.drawRect(f2, S1, f3, S1 + 1.0f, paint);
    }
}

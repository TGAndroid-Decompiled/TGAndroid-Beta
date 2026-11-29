package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class cn9 extends vm9 {
    public final Paint X;

    public cn9(zn9 zn9Var, Rect rect, int i) {
        super(zn9Var, rect, i);
        this.X = new Paint(1);
    }

    @Override
    public final int H() {
        Rect rect = this.b;
        return mk9.w(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return hm.L(32.0f) + rect.left + rect.right;
    }

    @Override
    public final void V(Canvas canvas) {
        int i;
        int i2;
        float f;
        zn9 zn9Var = this.a;
        if (zn9Var.D()) {
            i = brb.xl;
        } else {
            i = brb.wl;
        }
        int v0 = brb.v0(i, zn9Var.D);
        Paint paint = this.X;
        paint.setColor(v0);
        float f2 = -zn9Var.S;
        int i3 = zn9Var.C + zn9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (zn9Var.s) {
            if (this.S) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.R) {
                f4 = 1.0f;
            }
            f4 = hm.R1(f, f4, zn9Var.t);
        } else if (this.R) {
            f4 = 1.0f;
        }
        bn9 bn9Var = this.M;
        if (bn9Var != null) {
            i2 = bn9Var.b.bottom;
        } else {
            i2 = 0;
        }
        float R1 = hm.R1((-1.0f) - i2, hm.L(6.0f), f4);
        canvas.drawRect(f2, R1, f3, R1 + 1.0f, paint);
    }
}

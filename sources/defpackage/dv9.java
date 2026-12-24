package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class dv9 extends wu9 {
    public final Paint Z;

    public dv9(aw9 aw9Var, Rect rect, int i) {
        super(aw9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return nu9.w(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return bm.M(32.0f) + rect.left + rect.right;
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        float f;
        aw9 aw9Var = this.a;
        if (aw9Var.D()) {
            i = p0c.pl;
        } else {
            i = p0c.ol;
        }
        int u0 = p0c.u0(i, aw9Var.D);
        Paint paint = this.Z;
        paint.setColor(u0);
        float f2 = -aw9Var.S;
        int i3 = aw9Var.C + aw9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (aw9Var.s) {
            if (this.U) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.T) {
                f4 = 1.0f;
            }
            f4 = bm.V1(f, f4, aw9Var.t);
        } else if (this.T) {
            f4 = 1.0f;
        }
        cv9 cv9Var = this.O;
        if (cv9Var != null) {
            i2 = cv9Var.b.bottom;
        } else {
            i2 = 0;
        }
        float V1 = bm.V1((-1.0f) - i2, bm.M(6.0f), f4);
        canvas.drawRect(f2, V1, f3, V1 + 1.0f, paint);
    }
}

package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class ct9 extends vs9 {
    public final Paint Z;

    public ct9(zt9 zt9Var, Rect rect, int i) {
        super(zt9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return ms9.v(6.0f, rect.top, 1) + rect.bottom;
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
        zt9 zt9Var = this.a;
        if (zt9Var.D()) {
            i = vxb.pl;
        } else {
            i = vxb.ol;
        }
        int u0 = vxb.u0(i, zt9Var.D);
        Paint paint = this.Z;
        paint.setColor(u0);
        float f2 = -zt9Var.S;
        int i3 = zt9Var.C + zt9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (zt9Var.s) {
            if (this.U) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.T) {
                f4 = 1.0f;
            }
            f4 = bm.U1(f, f4, zt9Var.t);
        } else if (this.T) {
            f4 = 1.0f;
        }
        bt9 bt9Var = this.O;
        if (bt9Var != null) {
            i2 = bt9Var.b.bottom;
        } else {
            i2 = 0;
        }
        float U1 = bm.U1((-1.0f) - i2, bm.M(6.0f), f4);
        canvas.drawRect(f2, U1, f3, U1 + 1.0f, paint);
    }
}

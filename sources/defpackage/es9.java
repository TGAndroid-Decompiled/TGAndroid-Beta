package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class es9 extends xr9 {
    public final Paint Z;

    public es9(bt9 bt9Var, Rect rect, int i) {
        super(bt9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return op9.w(6.0f, rect.top, 1) + rect.bottom;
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
        bt9 bt9Var = this.a;
        if (bt9Var.D()) {
            i = nwb.vl;
        } else {
            i = nwb.ul;
        }
        int w0 = nwb.w0(i, bt9Var.D);
        Paint paint = this.Z;
        paint.setColor(w0);
        float f2 = -bt9Var.S;
        int i3 = bt9Var.C + bt9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (bt9Var.s) {
            if (this.U) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.T) {
                f4 = 1.0f;
            }
            f4 = bm.U1(f, f4, bt9Var.t);
        } else if (this.T) {
            f4 = 1.0f;
        }
        ds9 ds9Var = this.O;
        if (ds9Var != null) {
            i2 = ds9Var.b.bottom;
        } else {
            i2 = 0;
        }
        float U1 = bm.U1((-1.0f) - i2, bm.M(6.0f), f4);
        canvas.drawRect(f2, U1, f3, U1 + 1.0f, paint);
    }
}

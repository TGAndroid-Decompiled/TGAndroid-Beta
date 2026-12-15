package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class ft9 extends ys9 {
    public final Paint Z;

    public ft9(cu9 cu9Var, Rect rect, int i) {
        super(cu9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return ps9.v(6.0f, rect.top, 1) + rect.bottom;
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
        cu9 cu9Var = this.a;
        if (cu9Var.D()) {
            i = cyb.pl;
        } else {
            i = cyb.ol;
        }
        int u0 = cyb.u0(i, cu9Var.D);
        Paint paint = this.Z;
        paint.setColor(u0);
        float f2 = -cu9Var.S;
        int i3 = cu9Var.C + cu9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (cu9Var.s) {
            if (this.U) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.T) {
                f4 = 1.0f;
            }
            f4 = bm.U1(f, f4, cu9Var.t);
        } else if (this.T) {
            f4 = 1.0f;
        }
        et9 et9Var = this.O;
        if (et9Var != null) {
            i2 = et9Var.b.bottom;
        } else {
            i2 = 0;
        }
        float U1 = bm.U1((-1.0f) - i2, bm.M(6.0f), f4);
        canvas.drawRect(f2, U1, f3, U1 + 1.0f, paint);
    }
}

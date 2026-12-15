package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class it9 extends bt9 {
    public final Paint Z;

    public it9(gu9 gu9Var, Rect rect, int i) {
        super(gu9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return ss9.v(6.0f, rect.top, 1) + rect.bottom;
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
        gu9 gu9Var = this.a;
        if (gu9Var.D()) {
            i = gyb.pl;
        } else {
            i = gyb.ol;
        }
        int u0 = gyb.u0(i, gu9Var.D);
        Paint paint = this.Z;
        paint.setColor(u0);
        float f2 = -gu9Var.S;
        int i3 = gu9Var.C + gu9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (gu9Var.s) {
            if (this.U) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.T) {
                f4 = 1.0f;
            }
            f4 = bm.U1(f, f4, gu9Var.t);
        } else if (this.T) {
            f4 = 1.0f;
        }
        ht9 ht9Var = this.O;
        if (ht9Var != null) {
            i2 = ht9Var.b.bottom;
        } else {
            i2 = 0;
        }
        float U1 = bm.U1((-1.0f) - i2, bm.M(6.0f), f4);
        canvas.drawRect(f2, U1, f3, U1 + 1.0f, paint);
    }
}

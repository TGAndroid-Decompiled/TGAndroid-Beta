package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class jr9 extends cr9 {
    public final Paint Z;

    public jr9(gs9 gs9Var, Rect rect, int i) {
        super(gs9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return to9.w(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return ul.M(32.0f) + rect.left + rect.right;
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        float f;
        gs9 gs9Var = this.a;
        if (gs9Var.D()) {
            i = svb.vl;
        } else {
            i = svb.ul;
        }
        int w0 = svb.w0(i, gs9Var.D);
        Paint paint = this.Z;
        paint.setColor(w0);
        float f2 = -gs9Var.S;
        int i3 = gs9Var.C + gs9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (gs9Var.s) {
            if (this.U) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.T) {
                f4 = 1.0f;
            }
            f4 = ul.T1(f, f4, gs9Var.t);
        } else if (this.T) {
            f4 = 1.0f;
        }
        ir9 ir9Var = this.O;
        if (ir9Var != null) {
            i2 = ir9Var.b.bottom;
        } else {
            i2 = 0;
        }
        float T1 = ul.T1((-1.0f) - i2, ul.M(6.0f), f4);
        canvas.drawRect(f2, T1, f3, T1 + 1.0f, paint);
    }
}

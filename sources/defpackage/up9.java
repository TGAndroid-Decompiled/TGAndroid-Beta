package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class up9 extends np9 {
    public final Paint Z;

    public up9(rq9 rq9Var, Rect rect, int i) {
        super(rq9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return ep9.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return pl.M(32.0f) + rect.left + rect.right;
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        float f;
        rq9 rq9Var = this.a;
        if (rq9Var.D()) {
            i = wtb.xl;
        } else {
            i = wtb.wl;
        }
        int v0 = wtb.v0(i, rq9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        float f2 = -rq9Var.S;
        int i3 = rq9Var.C + rq9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (rq9Var.s) {
            if (this.U) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.T) {
                f4 = 1.0f;
            }
            f4 = pl.T1(f, f4, rq9Var.t);
        } else if (this.T) {
            f4 = 1.0f;
        }
        tp9 tp9Var = this.O;
        if (tp9Var != null) {
            i2 = tp9Var.b.bottom;
        } else {
            i2 = 0;
        }
        float T1 = pl.T1((-1.0f) - i2, pl.M(6.0f), f4);
        canvas.drawRect(f2, T1, f3, T1 + 1.0f, paint);
    }
}

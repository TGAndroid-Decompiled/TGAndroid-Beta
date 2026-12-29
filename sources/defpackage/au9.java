package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class au9 extends tt9 {
    public final Paint c0;

    public au9(xu9 xu9Var, Rect rect, int i) {
        super(xu9Var, rect, i);
        this.c0 = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return y69.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return nm.M(32.0f) + rect.left + rect.right;
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        float f;
        xu9 xu9Var = this.a;
        if (xu9Var.D()) {
            i = yle.pl;
        } else {
            i = yle.ol;
        }
        int u0 = yle.u0(i, xu9Var.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        float f2 = -xu9Var.S;
        int i3 = xu9Var.C + xu9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (xu9Var.s) {
            if (this.X) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.W) {
                f4 = 1.0f;
            }
            f4 = nm.V1(f, f4, xu9Var.t);
        } else if (this.W) {
            f4 = 1.0f;
        }
        zt9 zt9Var = this.R;
        if (zt9Var != null) {
            i2 = zt9Var.b.bottom;
        } else {
            i2 = 0;
        }
        float V1 = nm.V1((-1.0f) - i2, nm.M(6.0f), f4);
        canvas.drawRect(f2, V1, f3, V1 + 1.0f, paint);
    }
}

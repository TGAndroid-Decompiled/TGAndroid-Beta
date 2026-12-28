package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class is9 extends bs9 {
    public final Paint c0;

    public is9(ft9 ft9Var, Rect rect, int i) {
        super(ft9Var, rect, i);
        this.c0 = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return g59.v(6.0f, rect.top, 1) + rect.bottom;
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
        ft9 ft9Var = this.a;
        if (ft9Var.D()) {
            i = aje.pl;
        } else {
            i = aje.ol;
        }
        int u0 = aje.u0(i, ft9Var.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        float f2 = -ft9Var.S;
        int i3 = ft9Var.C + ft9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (ft9Var.s) {
            if (this.X) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.W) {
                f4 = 1.0f;
            }
            f4 = nm.V1(f, f4, ft9Var.t);
        } else if (this.W) {
            f4 = 1.0f;
        }
        hs9 hs9Var = this.R;
        if (hs9Var != null) {
            i2 = hs9Var.b.bottom;
        } else {
            i2 = 0;
        }
        float V1 = nm.V1((-1.0f) - i2, nm.M(6.0f), f4);
        canvas.drawRect(f2, V1, f3, V1 + 1.0f, paint);
    }
}

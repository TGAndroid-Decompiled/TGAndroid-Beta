package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class gt9 extends zs9 {
    public final Paint Z;

    public gt9(du9 du9Var, Rect rect, int i) {
        super(du9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return qs9.v(6.0f, rect.top, 1) + rect.bottom;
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
        du9 du9Var = this.a;
        if (du9Var.D()) {
            i = eyb.pl;
        } else {
            i = eyb.ol;
        }
        int u0 = eyb.u0(i, du9Var.D);
        Paint paint = this.Z;
        paint.setColor(u0);
        float f2 = -du9Var.S;
        int i3 = du9Var.C + du9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (du9Var.s) {
            if (this.U) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.T) {
                f4 = 1.0f;
            }
            f4 = bm.U1(f, f4, du9Var.t);
        } else if (this.T) {
            f4 = 1.0f;
        }
        ft9 ft9Var = this.O;
        if (ft9Var != null) {
            i2 = ft9Var.b.bottom;
        } else {
            i2 = 0;
        }
        float U1 = bm.U1((-1.0f) - i2, bm.M(6.0f), f4);
        canvas.drawRect(f2, U1, f3, U1 + 1.0f, paint);
    }
}

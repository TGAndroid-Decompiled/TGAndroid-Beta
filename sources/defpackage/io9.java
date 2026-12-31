package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class io9 extends bo9 {
    public final Paint c0;

    public io9(fp9 fp9Var, Rect rect, int i) {
        super(fp9Var, rect, i);
        this.c0 = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return dd8.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return pm.M(32.0f) + rect.left + rect.right;
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        float f;
        fp9 fp9Var = this.a;
        if (fp9Var.D()) {
            i = ave.pl;
        } else {
            i = ave.ol;
        }
        int u0 = ave.u0(i, fp9Var.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        float f2 = -fp9Var.S;
        int i3 = fp9Var.C + fp9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (fp9Var.s) {
            if (this.X) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.W) {
                f4 = 1.0f;
            }
            f4 = pm.V1(f, f4, fp9Var.t);
        } else if (this.W) {
            f4 = 1.0f;
        }
        ho9 ho9Var = this.R;
        if (ho9Var != null) {
            i2 = ho9Var.b.bottom;
        } else {
            i2 = 0;
        }
        float V1 = pm.V1((-1.0f) - i2, pm.M(6.0f), f4);
        canvas.drawRect(f2, V1, f3, V1 + 1.0f, paint);
    }
}

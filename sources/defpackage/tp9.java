package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class tp9 extends mp9 {
    public final Paint Z;

    public tp9(qq9 qq9Var, Rect rect, int i) {
        super(qq9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return cn9.w(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return ol.M(32.0f) + rect.left + rect.right;
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        float f;
        qq9 qq9Var = this.a;
        if (qq9Var.D()) {
            i = wtb.xl;
        } else {
            i = wtb.wl;
        }
        int v0 = wtb.v0(i, qq9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        float f2 = -qq9Var.S;
        int i3 = qq9Var.C + qq9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (qq9Var.s) {
            if (this.U) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.T) {
                f4 = 1.0f;
            }
            f4 = ol.S1(f, f4, qq9Var.t);
        } else if (this.T) {
            f4 = 1.0f;
        }
        sp9 sp9Var = this.O;
        if (sp9Var != null) {
            i2 = sp9Var.b.bottom;
        } else {
            i2 = 0;
        }
        float S1 = ol.S1((-1.0f) - i2, ol.M(6.0f), f4);
        canvas.drawRect(f2, S1, f3, S1 + 1.0f, paint);
    }
}

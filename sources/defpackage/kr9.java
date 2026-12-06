package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
public final class kr9 extends cr9 {
    public final Paint Z;

    public kr9(gs9 gs9Var, Rect rect, int i) {
        super(gs9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return ul.M(12.0f) + rect.top + rect.bottom;
    }

    @Override
    public final int L() {
        return ul.M(32.0f);
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        gs9 gs9Var = this.a;
        int i2 = gs9Var.C;
        int i3 = gs9Var.S;
        int i4 = i2 + i3 + gs9Var.T;
        Rect rect = this.b;
        int i5 = rect.left;
        int i6 = (i4 - i5) - rect.right;
        int i7 = i6 / 2;
        float f = (((i6 - i7) / 2.0f) - i3) + i5;
        float M = (ul.M(12.0f) - ul.M(1.0f)) / 2.0f;
        if (gs9Var.D()) {
            i = svb.ll;
        } else {
            i = svb.kl;
        }
        int w0 = svb.w0(i, gs9Var.D);
        Paint paint = this.Z;
        paint.setColor(w0);
        RectF rectF = ul.P;
        rectF.set(f, M, i7 + f, ul.M(1.0f) + M);
        canvas.drawRoundRect(rectF, ul.M(0.5f), ul.M(0.5f), paint);
    }
}

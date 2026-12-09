package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class iq8 extends vd2 {
    private final Path Nd;
    public final Paint Od;
    public final byte[] Pd;
    public final int Qd;
    public final int Rd;
    public final kq8 Sd;

    public iq8(kq8 kq8Var, Context context, int i, iwb iwbVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, iwbVar);
        this.Sd = kq8Var;
        this.Pd = bArr;
        this.Qd = i2;
        this.Rd = i3;
        this.Nd = new Path();
        this.Od = new Paint(1);
    }

    @Override
    public final void i1(Canvas canvas) {
        this.U4 = 0;
        this.V4 = this.S4.size() - 1;
        this.W4 = (-bm.M(7.0f)) * this.Sd.E;
        super.i1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        int X1 = X1(this.Pd);
        float W1 = W1(X1);
        float V1 = V1(X1);
        RectF rectF = bm.P;
        rectF.set(getPollButtonsLeft(), W1, getPollButtonsRight(), V1);
        float f2 = rectF.top;
        float M = bm.M(3.0f);
        kq8 kq8Var = this.Sd;
        if (kq8Var.W) {
            f = -bm.M(3.0f);
        } else {
            f = 0.0f;
        }
        rectF.top = bm.U1(M, f, kq8Var.E) + f2;
        float f3 = rectF.bottom;
        boolean z = kq8Var.W;
        float M2 = bm.M(3.0f);
        if (!z) {
            M2 = bm.U1(M2, 0.0f, kq8Var.E);
        }
        rectF.bottom = f3 + M2;
        this.Nd.rewind();
        this.Nd.addRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
        Paint paint = this.Od;
        paint.setColor(0);
        paint.setShadowLayer(bm.M(2.0f), 0.0f, bm.M(0.66f), nwb.r1(kq8Var.E * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), paint);
        canvas.clipPath(this.Nd);
        c1(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Qd, this.Rd);
    }

    @Override
    public final void setPressed(boolean z) {
    }
}

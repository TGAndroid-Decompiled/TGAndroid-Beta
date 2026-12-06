package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class dp8 extends qd2 {
    private final Path Nd;
    public final Paint Od;
    public final byte[] Pd;
    public final int Qd;
    public final int Rd;
    public final fp8 Sd;

    public dp8(fp8 fp8Var, Context context, int i, nvb nvbVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, nvbVar);
        this.Sd = fp8Var;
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
        this.W4 = (-ul.M(7.0f)) * this.Sd.E;
        super.i1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        int X1 = X1(this.Pd);
        float W1 = W1(X1);
        float V1 = V1(X1);
        RectF rectF = ul.P;
        rectF.set(getPollButtonsLeft(), W1, getPollButtonsRight(), V1);
        float f2 = rectF.top;
        float M = ul.M(3.0f);
        fp8 fp8Var = this.Sd;
        if (fp8Var.W) {
            f = -ul.M(3.0f);
        } else {
            f = 0.0f;
        }
        rectF.top = ul.T1(M, f, fp8Var.E) + f2;
        float f3 = rectF.bottom;
        boolean z = fp8Var.W;
        float M2 = ul.M(3.0f);
        if (!z) {
            M2 = ul.T1(M2, 0.0f, fp8Var.E);
        }
        rectF.bottom = f3 + M2;
        this.Nd.rewind();
        this.Nd.addRoundRect(rectF, ul.M(8.0f), ul.M(8.0f), Path.Direction.CW);
        Paint paint = this.Od;
        paint.setColor(0);
        paint.setShadowLayer(ul.M(2.0f), 0.0f, ul.M(0.66f), svb.r1(fp8Var.E * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, ul.M(8.0f), ul.M(8.0f), paint);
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

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class tq8 extends od2 {
    private final Path Ke;
    public final Paint Le;
    public final byte[] Me;
    public final int Ne;
    public final int Oe;
    public final vq8 Pe;

    public tq8(vq8 vq8Var, Context context, int i, wie wieVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, wieVar);
        this.Pe = vq8Var;
        this.Me = bArr;
        this.Ne = i2;
        this.Oe = i3;
        this.Ke = new Path();
        this.Le = new Paint(1);
    }

    @Override
    public final void l1(Canvas canvas) {
        this.Y4 = 0;
        this.Z4 = this.W4.size() - 1;
        this.a5 = (-nm.M(7.0f)) * this.Pe.H;
        super.l1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        int c2 = c2(this.Me);
        float b2 = b2(c2);
        float a2 = a2(c2);
        RectF rectF = nm.P;
        rectF.set(getPollButtonsLeft(), b2, getPollButtonsRight(), a2);
        float f2 = rectF.top;
        float M = nm.M(3.0f);
        vq8 vq8Var = this.Pe;
        if (vq8Var.Z) {
            f = -nm.M(3.0f);
        } else {
            f = 0.0f;
        }
        rectF.top = nm.V1(M, f, vq8Var.H) + f2;
        float f3 = rectF.bottom;
        boolean z = vq8Var.Z;
        float M2 = nm.M(3.0f);
        if (!z) {
            M2 = nm.V1(M2, 0.0f, vq8Var.H);
        }
        rectF.bottom = f3 + M2;
        this.Ke.rewind();
        this.Ke.addRoundRect(rectF, nm.M(8.0f), nm.M(8.0f), Path.Direction.CW);
        Paint paint = this.Le;
        paint.setColor(0);
        paint.setShadowLayer(nm.M(2.0f), 0.0f, nm.M(0.66f), aje.q1(vq8Var.H * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, nm.M(8.0f), nm.M(8.0f), paint);
        canvas.clipPath(this.Ke);
        f1(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Ne, this.Oe);
    }

    @Override
    public final void setPressed(boolean z) {
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class iz8 extends eg2 {
    private final Path Ke;
    public final Paint Le;
    public final byte[] Me;
    public final int Ne;
    public final int Oe;
    public final kz8 Pe;

    public iz8(kz8 kz8Var, Context context, int i, h8c h8cVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, h8cVar);
        this.Pe = kz8Var;
        this.Me = bArr;
        this.Ne = i2;
        this.Oe = i3;
        this.Ke = new Path();
        this.Le = new Paint(1);
    }

    @Override
    public final void k1(Canvas canvas) {
        this.Y4 = 0;
        this.Z4 = this.W4.size() - 1;
        this.a5 = (-cn.M(7.0f)) * this.Pe.H;
        super.k1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        int b2 = b2(this.Me);
        float a2 = a2(b2);
        float Z1 = Z1(b2);
        RectF rectF = cn.P;
        rectF.set(getPollButtonsLeft(), a2, getPollButtonsRight(), Z1);
        float f2 = rectF.top;
        float M = cn.M(3.0f);
        kz8 kz8Var = this.Pe;
        if (kz8Var.Z) {
            f = -cn.M(3.0f);
        } else {
            f = 0.0f;
        }
        rectF.top = cn.V1(M, f, kz8Var.H) + f2;
        float f3 = rectF.bottom;
        boolean z = kz8Var.Z;
        float M2 = cn.M(3.0f);
        if (!z) {
            M2 = cn.V1(M2, 0.0f, kz8Var.H);
        }
        rectF.bottom = f3 + M2;
        this.Ke.rewind();
        this.Ke.addRoundRect(rectF, cn.M(8.0f), cn.M(8.0f), Path.Direction.CW);
        Paint paint = this.Le;
        paint.setColor(0);
        paint.setShadowLayer(cn.M(2.0f), 0.0f, cn.M(0.66f), l8c.q1(kz8Var.H * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, cn.M(8.0f), cn.M(8.0f), paint);
        canvas.clipPath(this.Ke);
        e1(canvas);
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

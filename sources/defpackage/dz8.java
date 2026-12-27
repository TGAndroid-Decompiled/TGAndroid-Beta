package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class dz8 extends wf2 {
    private final Path Ke;
    public final Paint Le;
    public final byte[] Me;
    public final int Ne;
    public final int Oe;
    public final fz8 Pe;

    public dz8(fz8 fz8Var, Context context, int i, krd krdVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, krdVar);
        this.Pe = fz8Var;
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
        this.a5 = (-an.M(7.0f)) * this.Pe.H;
        super.l1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        int c2 = c2(this.Me);
        float b2 = b2(c2);
        float a2 = a2(c2);
        RectF rectF = an.P;
        rectF.set(getPollButtonsLeft(), b2, getPollButtonsRight(), a2);
        float f2 = rectF.top;
        float M = an.M(3.0f);
        fz8 fz8Var = this.Pe;
        if (fz8Var.Z) {
            f = -an.M(3.0f);
        } else {
            f = 0.0f;
        }
        rectF.top = an.V1(M, f, fz8Var.H) + f2;
        float f3 = rectF.bottom;
        boolean z = fz8Var.Z;
        float M2 = an.M(3.0f);
        if (!z) {
            M2 = an.V1(M2, 0.0f, fz8Var.H);
        }
        rectF.bottom = f3 + M2;
        this.Ke.rewind();
        this.Ke.addRoundRect(rectF, an.M(8.0f), an.M(8.0f), Path.Direction.CW);
        Paint paint = this.Le;
        paint.setColor(0);
        paint.setShadowLayer(an.M(2.0f), 0.0f, an.M(0.66f), ord.q1(fz8Var.H * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, an.M(8.0f), an.M(8.0f), paint);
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

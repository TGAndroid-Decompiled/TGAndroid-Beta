package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class qn8 extends hc2 {
    private final Path Ye;
    public final Paint Ze;
    public final byte[] af;
    public final int bf;
    public final int cf;
    public final sn8 df;

    public qn8(sn8 sn8Var, Context context, int i, wue wueVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, wueVar);
        this.df = sn8Var;
        this.af = bArr;
        this.bf = i2;
        this.cf = i3;
        this.Ye = new Path();
        this.Ze = new Paint(1);
    }

    @Override
    public final void l1(Canvas canvas) {
        this.Y4 = 0;
        this.Z4 = this.W4.size() - 1;
        this.a5 = (-pm.M(7.0f)) * this.df.H;
        super.l1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        int e2 = e2(this.af);
        float d2 = d2(e2);
        float c2 = c2(e2);
        RectF rectF = pm.P;
        rectF.set(getPollButtonsLeft(), d2, getPollButtonsRight(), c2);
        float f2 = rectF.top;
        float M = pm.M(3.0f);
        sn8 sn8Var = this.df;
        if (sn8Var.Z) {
            f = -pm.M(3.0f);
        } else {
            f = 0.0f;
        }
        rectF.top = pm.V1(M, f, sn8Var.H) + f2;
        float f3 = rectF.bottom;
        boolean z = sn8Var.Z;
        float M2 = pm.M(3.0f);
        if (!z) {
            M2 = pm.V1(M2, 0.0f, sn8Var.H);
        }
        rectF.bottom = f3 + M2;
        this.Ye.rewind();
        this.Ye.addRoundRect(rectF, pm.M(8.0f), pm.M(8.0f), Path.Direction.CW);
        Paint paint = this.Ze;
        paint.setColor(0);
        paint.setShadowLayer(pm.M(2.0f), 0.0f, pm.M(0.66f), ave.q1(sn8Var.H * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, pm.M(8.0f), pm.M(8.0f), paint);
        canvas.clipPath(this.Ye);
        f1(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.bf, this.cf);
    }

    @Override
    public final void setPressed(boolean z) {
    }
}

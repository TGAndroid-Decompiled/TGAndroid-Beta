package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class us8 extends yd2 {
    public final Paint Ae;
    public final byte[] Be;
    public final int Ce;
    public final int De;
    public final ws8 Ee;
    private final Path ze;

    public us8(ws8 ws8Var, Context context, int i, k0c k0cVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, k0cVar);
        this.Ee = ws8Var;
        this.Be = bArr;
        this.Ce = i2;
        this.De = i3;
        this.ze = new Path();
        this.Ae = new Paint(1);
    }

    @Override
    public final void j1(Canvas canvas) {
        this.V4 = 0;
        this.W4 = this.T4.size() - 1;
        this.X4 = (-bm.M(7.0f)) * this.Ee.E;
        super.j1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        int b2 = b2(this.Be);
        float a2 = a2(b2);
        float Z1 = Z1(b2);
        RectF rectF = bm.P;
        rectF.set(getPollButtonsLeft(), a2, getPollButtonsRight(), Z1);
        float f2 = rectF.top;
        float M = bm.M(3.0f);
        ws8 ws8Var = this.Ee;
        if (ws8Var.W) {
            f = -bm.M(3.0f);
        } else {
            f = 0.0f;
        }
        rectF.top = bm.V1(M, f, ws8Var.E) + f2;
        float f3 = rectF.bottom;
        boolean z = ws8Var.W;
        float M2 = bm.M(3.0f);
        if (!z) {
            M2 = bm.V1(M2, 0.0f, ws8Var.E);
        }
        rectF.bottom = f3 + M2;
        this.ze.rewind();
        this.ze.addRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
        Paint paint = this.Ae;
        paint.setColor(0);
        paint.setShadowLayer(bm.M(2.0f), 0.0f, bm.M(0.66f), p0c.p1(ws8Var.E * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), paint);
        canvas.clipPath(this.ze);
        d1(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Ce, this.De);
    }

    @Override
    public final void setPressed(boolean z) {
    }
}

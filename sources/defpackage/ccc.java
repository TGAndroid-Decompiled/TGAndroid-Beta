package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class ccc extends bf2 {
    private final Path qe;
    public final Paint re;
    public final int se;
    public final int te;
    public final int ue;
    public final ecc ve;

    public ccc(ecc eccVar, Context context, int i, f6c f6cVar, int i2, int i3, int i4) {
        super(context, i, false, null, f6cVar);
        this.ve = eccVar;
        this.se = i2;
        this.te = i3;
        this.ue = i4;
        this.qe = new Path();
        this.re = new Paint(1);
    }

    @Override
    public final void i1(Canvas canvas) {
        this.Y4 = 0;
        this.Z4 = this.W4.size() - 1;
        super.i1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int f2 = f2(this.se);
        float X1 = X1(f2);
        float W1 = W1(f2);
        RectF rectF = cm.P;
        rectF.set(getPollButtonsLeft(), X1, getPollButtonsRight(), W1);
        this.qe.rewind();
        this.qe.addRoundRect(rectF, cm.M(8.0f), cm.M(8.0f), Path.Direction.CW);
        Paint paint = this.re;
        paint.setColor(0);
        paint.setShadowLayer(cm.M(2.0f), 0.0f, cm.M(0.66f), j6c.p1(this.ve.y * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, cm.M(8.0f), cm.M(8.0f), paint);
        canvas.clipPath(this.qe);
        c1(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.te, this.ue);
    }

    @Override
    public final void setPressed(boolean z) {
    }
}

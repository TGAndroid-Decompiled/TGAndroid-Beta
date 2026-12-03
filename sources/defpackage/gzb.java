package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class gzb extends ld2 {
    private final Path Pd;
    public final Paint Qd;
    public final int Rd;
    public final int Sd;
    public final int Td;
    public final izb Ud;

    public gzb(izb izbVar, Context context, int i, rtb rtbVar, int i2, int i3, int i4) {
        super(context, i, false, null, rtbVar);
        this.Ud = izbVar;
        this.Rd = i2;
        this.Sd = i3;
        this.Td = i4;
        this.Pd = new Path();
        this.Qd = new Paint(1);
    }

    @Override
    public final void j1(Canvas canvas) {
        this.V4 = 0;
        this.W4 = this.T4.size() - 1;
        super.j1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int e2 = e2(this.Rd);
        float X1 = X1(e2);
        float W1 = W1(e2);
        RectF rectF = ol.P;
        rectF.set(getPollButtonsLeft(), X1, getPollButtonsRight(), W1);
        this.Pd.rewind();
        this.Pd.addRoundRect(rectF, ol.M(8.0f), ol.M(8.0f), Path.Direction.CW);
        Paint paint = this.Qd;
        paint.setColor(0);
        paint.setShadowLayer(ol.M(2.0f), 0.0f, ol.M(0.66f), wtb.p1(this.Ud.y * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, ol.M(8.0f), ol.M(8.0f), paint);
        canvas.clipPath(this.Pd);
        d1(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Sd, this.Td);
    }

    @Override
    public final void setPressed(boolean z) {
    }
}

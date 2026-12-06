package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class d1c extends qd2 {
    private final Path Nd;
    public final Paint Od;
    public final int Pd;
    public final int Qd;
    public final int Rd;
    public final f1c Sd;

    public d1c(f1c f1cVar, Context context, int i, nvb nvbVar, int i2, int i3, int i4) {
        super(context, i, false, null, nvbVar);
        this.Sd = f1cVar;
        this.Pd = i2;
        this.Qd = i3;
        this.Rd = i4;
        this.Nd = new Path();
        this.Od = new Paint(1);
    }

    @Override
    public final void i1(Canvas canvas) {
        this.U4 = 0;
        this.V4 = this.S4.size() - 1;
        super.i1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int d2 = d2(this.Pd);
        float W1 = W1(d2);
        float V1 = V1(d2);
        RectF rectF = ul.P;
        rectF.set(getPollButtonsLeft(), W1, getPollButtonsRight(), V1);
        this.Nd.rewind();
        this.Nd.addRoundRect(rectF, ul.M(8.0f), ul.M(8.0f), Path.Direction.CW);
        Paint paint = this.Od;
        paint.setColor(0);
        paint.setShadowLayer(ul.M(2.0f), 0.0f, ul.M(0.66f), svb.r1(this.Sd.y * 0.2f, -16777216));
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

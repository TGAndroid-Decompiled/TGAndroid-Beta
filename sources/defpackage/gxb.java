package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class gxb extends fc2 {
    private final Path Md;
    public final Paint Nd;
    public final int Od;
    public final int Pd;
    public final int Qd;
    public final ixb Rd;

    public gxb(ixb ixbVar, Context context, int i, trb trbVar, int i2, int i3, int i4) {
        super(context, i, false, null, trbVar);
        this.Rd = ixbVar;
        this.Od = i2;
        this.Pd = i3;
        this.Qd = i4;
        this.Md = new Path();
        this.Nd = new Paint(1);
    }

    @Override
    public final void j1(Canvas canvas) {
        this.S4 = 0;
        this.T4 = this.Q4.size() - 1;
        super.j1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int e2 = e2(this.Od);
        float X1 = X1(e2);
        float W1 = W1(e2);
        RectF rectF = hl.P;
        rectF.set(getPollButtonsLeft(), X1, getPollButtonsRight(), W1);
        this.Md.rewind();
        this.Md.addRoundRect(rectF, hl.M(8.0f), hl.M(8.0f), Path.Direction.CW);
        Paint paint = this.Nd;
        paint.setColor(0);
        paint.setShadowLayer(hl.M(2.0f), 0.0f, hl.M(0.66f), xrb.p1(this.Rd.y * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, hl.M(8.0f), hl.M(8.0f), paint);
        canvas.clipPath(this.Md);
        d1(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Pd, this.Qd);
    }

    @Override
    public final void setPressed(boolean z) {
    }
}

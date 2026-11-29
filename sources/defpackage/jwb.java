package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class jwb extends bd2 {
    private final Path Md;
    public final Paint Nd;
    public final int Od;
    public final int Pd;
    public final int Qd;
    public final lwb Rd;

    public jwb(lwb lwbVar, Context context, int i, wqb wqbVar, int i2, int i3, int i4) {
        super(context, i, false, null, wqbVar);
        this.Rd = lwbVar;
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
        RectF rectF = hm.P;
        rectF.set(getPollButtonsLeft(), X1, getPollButtonsRight(), W1);
        this.Md.rewind();
        this.Md.addRoundRect(rectF, hm.L(8.0f), hm.L(8.0f), Path.Direction.CW);
        Paint paint = this.Nd;
        paint.setColor(0);
        paint.setShadowLayer(hm.L(2.0f), 0.0f, hm.L(0.66f), brb.p1(this.Rd.y * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, hm.L(8.0f), hm.L(8.0f), paint);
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

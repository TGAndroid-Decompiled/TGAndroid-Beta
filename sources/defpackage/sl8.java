package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class sl8 extends fc2 {
    private final Path Md;
    public final Paint Nd;
    public final byte[] Od;
    public final int Pd;
    public final int Qd;
    public final ul8 Rd;

    public sl8(ul8 ul8Var, Context context, int i, trb trbVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, trbVar);
        this.Rd = ul8Var;
        this.Od = bArr;
        this.Pd = i2;
        this.Qd = i3;
        this.Md = new Path();
        this.Nd = new Paint(1);
    }

    @Override
    public final void j1(Canvas canvas) {
        this.S4 = 0;
        this.T4 = this.Q4.size() - 1;
        this.U4 = (-hl.M(7.0f)) * this.Rd.E;
        super.j1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        int Y1 = Y1(this.Od);
        float X1 = X1(Y1);
        float W1 = W1(Y1);
        RectF rectF = hl.P;
        rectF.set(getPollButtonsLeft(), X1, getPollButtonsRight(), W1);
        float f2 = rectF.top;
        float M = hl.M(3.0f);
        ul8 ul8Var = this.Rd;
        if (ul8Var.W) {
            f = -hl.M(3.0f);
        } else {
            f = 0.0f;
        }
        rectF.top = hl.S1(M, f, ul8Var.E) + f2;
        float f3 = rectF.bottom;
        boolean z = ul8Var.W;
        float M2 = hl.M(3.0f);
        if (!z) {
            M2 = hl.S1(M2, 0.0f, ul8Var.E);
        }
        rectF.bottom = f3 + M2;
        this.Md.rewind();
        this.Md.addRoundRect(rectF, hl.M(8.0f), hl.M(8.0f), Path.Direction.CW);
        Paint paint = this.Nd;
        paint.setColor(0);
        paint.setShadowLayer(hl.M(2.0f), 0.0f, hl.M(0.66f), xrb.p1(ul8Var.E * 0.2f, -16777216));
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

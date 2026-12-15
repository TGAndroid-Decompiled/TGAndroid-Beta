package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class br8 extends yd2 {
    private final Path je;
    public final Paint ke;
    public final byte[] le;
    public final int me;
    public final int ne;
    public final dr8 oe;

    public br8(dr8 dr8Var, Context context, int i, yxb yxbVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, yxbVar);
        this.oe = dr8Var;
        this.le = bArr;
        this.me = i2;
        this.ne = i3;
        this.je = new Path();
        this.ke = new Paint(1);
    }

    @Override
    public final void i1(Canvas canvas) {
        this.V4 = 0;
        this.W4 = this.T4.size() - 1;
        this.X4 = (-bm.M(7.0f)) * this.oe.E;
        super.i1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        int X1 = X1(this.le);
        float W1 = W1(X1);
        float V1 = V1(X1);
        RectF rectF = bm.P;
        rectF.set(getPollButtonsLeft(), W1, getPollButtonsRight(), V1);
        float f2 = rectF.top;
        float M = bm.M(3.0f);
        dr8 dr8Var = this.oe;
        if (dr8Var.W) {
            f = -bm.M(3.0f);
        } else {
            f = 0.0f;
        }
        rectF.top = bm.U1(M, f, dr8Var.E) + f2;
        float f3 = rectF.bottom;
        boolean z = dr8Var.W;
        float M2 = bm.M(3.0f);
        if (!z) {
            M2 = bm.U1(M2, 0.0f, dr8Var.E);
        }
        rectF.bottom = f3 + M2;
        this.je.rewind();
        this.je.addRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
        Paint paint = this.ke;
        paint.setColor(0);
        paint.setShadowLayer(bm.M(2.0f), 0.0f, bm.M(0.66f), cyb.p1(dr8Var.E * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), paint);
        canvas.clipPath(this.je);
        c1(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.me, this.ne);
    }

    @Override
    public final void setPressed(boolean z) {
    }
}

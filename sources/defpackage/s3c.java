package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class s3c extends yd2 {
    private final Path je;
    public final Paint ke;
    public final int le;
    public final int me;
    public final int ne;
    public final u3c oe;

    public s3c(u3c u3cVar, Context context, int i, ayb aybVar, int i2, int i3, int i4) {
        super(context, i, false, null, aybVar);
        this.oe = u3cVar;
        this.le = i2;
        this.me = i3;
        this.ne = i4;
        this.je = new Path();
        this.ke = new Paint(1);
    }

    @Override
    public final void i1(Canvas canvas) {
        this.V4 = 0;
        this.W4 = this.T4.size() - 1;
        super.i1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int e2 = e2(this.le);
        float W1 = W1(e2);
        float V1 = V1(e2);
        RectF rectF = bm.P;
        rectF.set(getPollButtonsLeft(), W1, getPollButtonsRight(), V1);
        this.je.rewind();
        this.je.addRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
        Paint paint = this.ke;
        paint.setColor(0);
        paint.setShadowLayer(bm.M(2.0f), 0.0f, bm.M(0.66f), eyb.p1(this.oe.y * 0.2f, -16777216));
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

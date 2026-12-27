package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class mxd extends wf2 {
    private final Path Ke;
    public final Paint Le;
    public final int Me;
    public final int Ne;
    public final int Oe;
    public final nxd Pe;

    public mxd(nxd nxdVar, Context context, int i, krd krdVar, int i2, int i3, int i4) {
        super(context, i, false, null, krdVar);
        this.Pe = nxdVar;
        this.Me = i2;
        this.Ne = i3;
        this.Oe = i4;
        this.Ke = new Path();
        this.Le = new Paint(1);
    }

    @Override
    public final void l1(Canvas canvas) {
        this.Y4 = 0;
        this.Z4 = this.W4.size() - 1;
        super.l1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int j2 = j2(this.Me);
        float b2 = b2(j2);
        float a2 = a2(j2);
        RectF rectF = an.P;
        rectF.set(getPollButtonsLeft(), b2, getPollButtonsRight(), a2);
        this.Ke.rewind();
        this.Ke.addRoundRect(rectF, an.M(8.0f), an.M(8.0f), Path.Direction.CW);
        Paint paint = this.Le;
        paint.setColor(0);
        paint.setShadowLayer(an.M(2.0f), 0.0f, an.M(0.66f), ord.q1(this.Pe.y * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, an.M(8.0f), an.M(8.0f), paint);
        canvas.clipPath(this.Ke);
        f1(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Ne, this.Oe);
    }

    @Override
    public final void setPressed(boolean z) {
    }
}

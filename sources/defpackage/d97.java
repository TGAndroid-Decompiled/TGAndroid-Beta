package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class d97 extends dra {
    public final Paint N0;
    public final ysb O0;

    public d97(Context context, ysb ysbVar) {
        super(context);
        this.O0 = ysbVar;
        this.N0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int v0 = ctb.v0(ctb.K5, this.O0);
        Paint paint = this.N0;
        paint.setColor(v0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - (getTextWidth() / 2.0f)) - gl.M(8.0f), height, paint);
        canvas.drawLine((getTextWidth() / 2.0f) + (getWidth() / 2.0f) + gl.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}

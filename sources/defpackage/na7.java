package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class na7 extends tta {
    public final Paint O0;
    public final nvb P0;

    public na7(Context context, nvb nvbVar) {
        super(context);
        this.P0 = nvbVar;
        this.O0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int w0 = svb.w0(svb.K5, this.P0);
        Paint paint = this.O0;
        paint.setColor(w0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - (getTextWidth() / 2.0f)) - ul.M(8.0f), height, paint);
        canvas.drawLine((getTextWidth() / 2.0f) + (getWidth() / 2.0f) + ul.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class id7 extends xxa {
    public final Paint O0;
    public final k0c P0;

    public id7(Context context, k0c k0cVar) {
        super(context);
        this.P0 = k0cVar;
        this.O0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int u0 = p0c.u0(p0c.E5, this.P0);
        Paint paint = this.O0;
        paint.setColor(u0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - (getTextWidth() / 2.0f)) - bm.M(8.0f), height, paint);
        canvas.drawLine((getTextWidth() / 2.0f) + (getWidth() / 2.0f) + bm.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}

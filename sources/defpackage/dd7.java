package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class dd7 extends bwa {
    public final Paint R0;
    public final ule S0;

    public dd7(Context context, ule uleVar) {
        super(context);
        this.S0 = uleVar;
        this.R0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int u0 = yle.u0(yle.E5, this.S0);
        Paint paint = this.R0;
        paint.setColor(u0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - (getTextWidth() / 2.0f)) - nm.M(8.0f), height, paint);
        canvas.drawLine((getTextWidth() / 2.0f) + (getWidth() / 2.0f) + nm.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}

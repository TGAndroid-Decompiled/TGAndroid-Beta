package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class gb7 extends kua {
    public final Paint O0;
    public final ewb P0;

    public gb7(Context context, ewb ewbVar) {
        super(context);
        this.P0 = ewbVar;
        this.O0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int w0 = jwb.w0(jwb.K5, this.P0);
        Paint paint = this.O0;
        paint.setColor(w0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - (getTextWidth() / 2.0f)) - am.M(8.0f), height, paint);
        canvas.drawLine((getTextWidth() / 2.0f) + (getWidth() / 2.0f) + am.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}

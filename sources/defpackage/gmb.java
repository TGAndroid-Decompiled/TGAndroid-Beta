package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class gmb extends fv7 {
    public final hmb z0;

    public gmb(hmb hmbVar, Context context) {
        super(13, null, context);
        this.z0 = hmbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = xtb.w0(null, xtb.j5, false);
        hmb hmbVar = this.z0;
        Paint paint = hmbVar.e;
        if (w0 != hmbVar.a) {
            hmbVar.a = w0;
            setTextColor(w0);
        }
        super.onDraw(canvas);
        float M = ol.M(31.0f);
        paint.setColor(xtb.w0(null, xtb.h7, false));
        canvas.drawLine(ol.M(2.0f), M, getMeasuredWidth() - ol.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - ol.M(31.0f);
        canvas.drawLine(ol.M(2.0f), measuredHeight, getMeasuredWidth() - ol.M(2.0f), measuredHeight, paint);
    }
}

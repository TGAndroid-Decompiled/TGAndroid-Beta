package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class fmb extends ev7 {
    public final gmb z0;

    public fmb(gmb gmbVar, Context context) {
        super(13, null, context);
        this.z0 = gmbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = wtb.w0(null, wtb.j5, false);
        gmb gmbVar = this.z0;
        Paint paint = gmbVar.e;
        if (w0 != gmbVar.a) {
            gmbVar.a = w0;
            setTextColor(w0);
        }
        super.onDraw(canvas);
        float M = ol.M(31.0f);
        paint.setColor(wtb.w0(null, wtb.h7, false));
        canvas.drawLine(ol.M(2.0f), M, getMeasuredWidth() - ol.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - ol.M(31.0f);
        canvas.drawLine(ol.M(2.0f), measuredHeight, getMeasuredWidth() - ol.M(2.0f), measuredHeight, paint);
    }
}

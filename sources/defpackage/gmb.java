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
        int w0 = wtb.w0(null, wtb.j5, false);
        hmb hmbVar = this.z0;
        Paint paint = hmbVar.e;
        if (w0 != hmbVar.a) {
            hmbVar.a = w0;
            setTextColor(w0);
        }
        super.onDraw(canvas);
        float M = pl.M(31.0f);
        paint.setColor(wtb.w0(null, wtb.h7, false));
        canvas.drawLine(pl.M(2.0f), M, getMeasuredWidth() - pl.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - pl.M(31.0f);
        canvas.drawLine(pl.M(2.0f), measuredHeight, getMeasuredWidth() - pl.M(2.0f), measuredHeight, paint);
    }
}

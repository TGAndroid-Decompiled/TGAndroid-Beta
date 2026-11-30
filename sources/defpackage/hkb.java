package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class hkb extends kt7 {
    public final ikb z0;

    public hkb(ikb ikbVar, Context context) {
        super(13, null, context);
        this.z0 = ikbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = xrb.w0(null, xrb.j5, false);
        ikb ikbVar = this.z0;
        Paint paint = ikbVar.e;
        if (w0 != ikbVar.a) {
            ikbVar.a = w0;
            setTextColor(w0);
        }
        super.onDraw(canvas);
        float M = hl.M(31.0f);
        paint.setColor(xrb.w0(null, xrb.h7, false));
        canvas.drawLine(hl.M(2.0f), M, getMeasuredWidth() - hl.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - hl.M(31.0f);
        canvas.drawLine(hl.M(2.0f), measuredHeight, getMeasuredWidth() - hl.M(2.0f), measuredHeight, paint);
    }
}

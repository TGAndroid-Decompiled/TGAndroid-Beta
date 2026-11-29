package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class kjb extends ns7 {
    public final ljb z0;

    public kjb(ljb ljbVar, Context context) {
        super(13, null, context);
        this.z0 = ljbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = brb.w0(null, brb.j5, false);
        ljb ljbVar = this.z0;
        Paint paint = ljbVar.e;
        if (w0 != ljbVar.a) {
            ljbVar.a = w0;
            setTextColor(w0);
        }
        super.onDraw(canvas);
        float L = hm.L(31.0f);
        paint.setColor(brb.w0(null, brb.h7, false));
        canvas.drawLine(hm.L(2.0f), L, getMeasuredWidth() - hm.L(2.0f), L, paint);
        float measuredHeight = getMeasuredHeight() - hm.L(31.0f);
        canvas.drawLine(hm.L(2.0f), measuredHeight, getMeasuredWidth() - hm.L(2.0f), measuredHeight, paint);
    }
}

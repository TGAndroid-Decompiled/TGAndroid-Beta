package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class ajb extends cs7 {
    public final bjb z0;

    public ajb(bjb bjbVar, Context context) {
        super(13, null, context);
        this.z0 = bjbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = pqb.w0(null, pqb.j5, false);
        bjb bjbVar = this.z0;
        Paint paint = bjbVar.e;
        if (w0 != bjbVar.a) {
            bjbVar.a = w0;
            setTextColor(w0);
        }
        super.onDraw(canvas);
        float M = gl.M(31.0f);
        paint.setColor(pqb.w0(null, pqb.h7, false));
        canvas.drawLine(gl.M(2.0f), M, getMeasuredWidth() - gl.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - gl.M(31.0f);
        canvas.drawLine(gl.M(2.0f), measuredHeight, getMeasuredWidth() - gl.M(2.0f), measuredHeight, paint);
    }
}

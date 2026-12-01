package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class mlb extends ou7 {
    public final nlb z0;

    public mlb(nlb nlbVar, Context context) {
        super(13, null, context);
        this.z0 = nlbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = ctb.w0(null, ctb.j5, false);
        nlb nlbVar = this.z0;
        Paint paint = nlbVar.e;
        if (w0 != nlbVar.a) {
            nlbVar.a = w0;
            setTextColor(w0);
        }
        super.onDraw(canvas);
        float M = gl.M(31.0f);
        paint.setColor(ctb.w0(null, ctb.h7, false));
        canvas.drawLine(gl.M(2.0f), M, getMeasuredWidth() - gl.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - gl.M(31.0f);
        canvas.drawLine(gl.M(2.0f), measuredHeight, getMeasuredWidth() - gl.M(2.0f), measuredHeight, paint);
    }
}

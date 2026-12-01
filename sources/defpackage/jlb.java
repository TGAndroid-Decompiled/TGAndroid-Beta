package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class jlb extends lu7 {
    public final klb z0;

    public jlb(klb klbVar, Context context) {
        super(13, null, context);
        this.z0 = klbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = zsb.w0(null, zsb.j5, false);
        klb klbVar = this.z0;
        Paint paint = klbVar.e;
        if (w0 != klbVar.a) {
            klbVar.a = w0;
            setTextColor(w0);
        }
        super.onDraw(canvas);
        float M = gl.M(31.0f);
        paint.setColor(zsb.w0(null, zsb.h7, false));
        canvas.drawLine(gl.M(2.0f), M, getMeasuredWidth() - gl.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - gl.M(31.0f);
        canvas.drawLine(gl.M(2.0f), measuredHeight, getMeasuredWidth() - gl.M(2.0f), measuredHeight, paint);
    }
}

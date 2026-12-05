package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class tnb extends pw7 {
    public final unb z0;

    public tnb(unb unbVar, Context context) {
        super(13, null, context);
        this.z0 = unbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = lvb.w0(null, lvb.j5, false);
        unb unbVar = this.z0;
        Paint paint = unbVar.e;
        if (w0 != unbVar.a) {
            unbVar.a = w0;
            setTextColor(w0);
        }
        super.onDraw(canvas);
        float M = pl.M(31.0f);
        paint.setColor(lvb.w0(null, lvb.h7, false));
        canvas.drawLine(pl.M(2.0f), M, getMeasuredWidth() - pl.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - pl.M(31.0f);
        canvas.drawLine(pl.M(2.0f), measuredHeight, getMeasuredWidth() - pl.M(2.0f), measuredHeight, paint);
    }
}

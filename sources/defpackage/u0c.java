package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class u0c extends h68 {
    public final v0c C0;

    public u0c(v0c v0cVar, Context context) {
        super(13, null, context);
        this.C0 = v0cVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = l8c.v0(null, l8c.d5, false);
        v0c v0cVar = this.C0;
        Paint paint = v0cVar.e;
        if (v0 != v0cVar.a) {
            v0cVar.a = v0;
            setTextColor(v0);
        }
        super.onDraw(canvas);
        float M = cn.M(31.0f);
        paint.setColor(l8c.v0(null, l8c.b7, false));
        canvas.drawLine(cn.M(2.0f), M, getMeasuredWidth() - cn.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - cn.M(31.0f);
        canvas.drawLine(cn.M(2.0f), measuredHeight, getMeasuredWidth() - cn.M(2.0f), measuredHeight, paint);
    }
}

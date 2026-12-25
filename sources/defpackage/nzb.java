package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class nzb extends t58 {
    public final ozb C0;

    public nzb(ozb ozbVar, Context context) {
        super(13, null, context);
        this.C0 = ozbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = d7c.v0(null, d7c.d5, false);
        ozb ozbVar = this.C0;
        Paint paint = ozbVar.e;
        if (v0 != ozbVar.a) {
            ozbVar.a = v0;
            setTextColor(v0);
        }
        super.onDraw(canvas);
        float M = cn.M(31.0f);
        paint.setColor(d7c.v0(null, d7c.b7, false));
        canvas.drawLine(cn.M(2.0f), M, getMeasuredWidth() - cn.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - cn.M(31.0f);
        canvas.drawLine(cn.M(2.0f), measuredHeight, getMeasuredWidth() - cn.M(2.0f), measuredHeight, paint);
    }
}

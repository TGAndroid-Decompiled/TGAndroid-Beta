package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class lqb extends oy7 {
    public final mqb z0;

    public lqb(mqb mqbVar, Context context) {
        super(13, null, context);
        this.z0 = mqbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = cyb.v0(null, cyb.d5, false);
        mqb mqbVar = this.z0;
        Paint paint = mqbVar.e;
        if (v0 != mqbVar.a) {
            mqbVar.a = v0;
            setTextColor(v0);
        }
        super.onDraw(canvas);
        float M = bm.M(31.0f);
        paint.setColor(cyb.v0(null, cyb.b7, false));
        canvas.drawLine(bm.M(2.0f), M, getMeasuredWidth() - bm.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - bm.M(31.0f);
        canvas.drawLine(bm.M(2.0f), measuredHeight, getMeasuredWidth() - bm.M(2.0f), measuredHeight, paint);
    }
}

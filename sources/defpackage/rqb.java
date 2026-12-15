package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class rqb extends ry7 {
    public final sqb z0;

    public rqb(sqb sqbVar, Context context) {
        super(13, null, context);
        this.z0 = sqbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = gyb.v0(null, gyb.d5, false);
        sqb sqbVar = this.z0;
        Paint paint = sqbVar.e;
        if (v0 != sqbVar.a) {
            sqbVar.a = v0;
            setTextColor(v0);
        }
        super.onDraw(canvas);
        float M = bm.M(31.0f);
        paint.setColor(gyb.v0(null, gyb.b7, false));
        canvas.drawLine(bm.M(2.0f), M, getMeasuredWidth() - bm.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - bm.M(31.0f);
        canvas.drawLine(bm.M(2.0f), measuredHeight, getMeasuredWidth() - bm.M(2.0f), measuredHeight, paint);
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class pqb extends py7 {
    public final qqb z0;

    public pqb(qqb qqbVar, Context context) {
        super(13, null, context);
        this.z0 = qqbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = eyb.v0(null, eyb.d5, false);
        qqb qqbVar = this.z0;
        Paint paint = qqbVar.e;
        if (v0 != qqbVar.a) {
            qqbVar.a = v0;
            setTextColor(v0);
        }
        super.onDraw(canvas);
        float M = bm.M(31.0f);
        paint.setColor(eyb.v0(null, eyb.b7, false));
        canvas.drawLine(bm.M(2.0f), M, getMeasuredWidth() - bm.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - bm.M(31.0f);
        canvas.drawLine(bm.M(2.0f), measuredHeight, getMeasuredWidth() - bm.M(2.0f), measuredHeight, paint);
    }
}

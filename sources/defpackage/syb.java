package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class syb extends s48 {
    public final tyb C0;

    public syb(tyb tybVar, Context context) {
        super(13, null, context);
        this.C0 = tybVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = j6c.v0(null, j6c.d5, false);
        tyb tybVar = this.C0;
        Paint paint = tybVar.e;
        if (v0 != tybVar.a) {
            tybVar.a = v0;
            setTextColor(v0);
        }
        super.onDraw(canvas);
        float M = cm.M(31.0f);
        paint.setColor(j6c.v0(null, j6c.b7, false));
        canvas.drawLine(cm.M(2.0f), M, getMeasuredWidth() - cm.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - cm.M(31.0f);
        canvas.drawLine(cm.M(2.0f), measuredHeight, getMeasuredWidth() - cm.M(2.0f), measuredHeight, paint);
    }
}

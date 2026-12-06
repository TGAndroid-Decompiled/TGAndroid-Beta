package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class bob extends ww7 {
    public final cob z0;

    public bob(cob cobVar, Context context) {
        super(13, null, context);
        this.z0 = cobVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int x0 = svb.x0(null, svb.j5, false);
        cob cobVar = this.z0;
        Paint paint = cobVar.e;
        if (x0 != cobVar.a) {
            cobVar.a = x0;
            setTextColor(x0);
        }
        super.onDraw(canvas);
        float M = ul.M(31.0f);
        paint.setColor(svb.x0(null, svb.h7, false));
        canvas.drawLine(ul.M(2.0f), M, getMeasuredWidth() - ul.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - ul.M(31.0f);
        canvas.drawLine(ul.M(2.0f), measuredHeight, getMeasuredWidth() - ul.M(2.0f), measuredHeight, paint);
    }
}

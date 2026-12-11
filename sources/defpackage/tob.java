package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class tob extends ox7 {
    public final uob z0;

    public tob(uob uobVar, Context context) {
        super(13, null, context);
        this.z0 = uobVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int x0 = jwb.x0(null, jwb.j5, false);
        uob uobVar = this.z0;
        Paint paint = uobVar.e;
        if (x0 != uobVar.a) {
            uobVar.a = x0;
            setTextColor(x0);
        }
        super.onDraw(canvas);
        float M = am.M(31.0f);
        paint.setColor(jwb.x0(null, jwb.h7, false));
        canvas.drawLine(am.M(2.0f), M, getMeasuredWidth() - am.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - am.M(31.0f);
        canvas.drawLine(am.M(2.0f), measuredHeight, getMeasuredWidth() - am.M(2.0f), measuredHeight, paint);
    }
}

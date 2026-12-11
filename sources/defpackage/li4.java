package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class li4 extends io {
    public final Paint s;
    public final mi4 w;

    public li4(mi4 mi4Var, Context context) {
        super(context, false, true, true);
        this.w = mi4Var;
        this.s = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        mi4 mi4Var = this.w;
        int a = mi4Var.x.a(mi4Var.w, false);
        setTextColor(a);
        if (jwb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        int r1 = jwb.r1(f, a);
        Paint paint = this.s;
        paint.setColor(r1);
        RectF rectF = am.P;
        rectF.set((getWidth() - getDrawable().c()) - am.O(9.32f), (getHeight() - am.O(14.66f)) / 2.0f, getWidth(), (am.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, am.M(4.0f), am.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}

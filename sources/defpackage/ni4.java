package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class ni4 extends io {
    public final Paint s;
    public final oi4 w;

    public ni4(oi4 oi4Var, Context context) {
        super(context, false, true, true);
        this.w = oi4Var;
        this.s = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        oi4 oi4Var = this.w;
        int a = oi4Var.x.a(oi4Var.w, false);
        setTextColor(a);
        if (nwb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        int r1 = nwb.r1(f, a);
        Paint paint = this.s;
        paint.setColor(r1);
        RectF rectF = bm.P;
        rectF.set((getWidth() - getDrawable().c()) - bm.O(9.32f), (getHeight() - bm.O(14.66f)) / 2.0f, getWidth(), (bm.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class on4 extends ip {
    public final Paint s;
    public final pn4 w;

    public on4(pn4 pn4Var, Context context) {
        super(context, false, true, true);
        this.w = pn4Var;
        this.s = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        pn4 pn4Var = this.w;
        int a = pn4Var.x.a(pn4Var.w, false);
        setTextColor(a);
        if (ord.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        int q1 = ord.q1(f, a);
        Paint paint = this.s;
        paint.setColor(q1);
        RectF rectF = an.P;
        rectF.set((getWidth() - getDrawable().c()) - an.O(9.32f), (getHeight() - an.O(14.66f)) / 2.0f, getWidth(), (an.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}

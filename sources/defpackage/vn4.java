package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class vn4 extends kp {
    public final Paint s;
    public final wn4 w;

    public vn4(wn4 wn4Var, Context context) {
        super(context, false, true, true);
        this.w = wn4Var;
        this.s = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        wn4 wn4Var = this.w;
        int a = wn4Var.x.a(wn4Var.w, false);
        setTextColor(a);
        if (l8c.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        int q1 = l8c.q1(f, a);
        Paint paint = this.s;
        paint.setColor(q1);
        RectF rectF = cn.P;
        rectF.set((getWidth() - getDrawable().c()) - cn.O(9.32f), (getHeight() - cn.O(14.66f)) / 2.0f, getWidth(), (cn.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class tn4 extends kp {
    public final Paint s;
    public final un4 w;

    public tn4(un4 un4Var, Context context) {
        super(context, false, true, true);
        this.w = un4Var;
        this.s = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        un4 un4Var = this.w;
        int a = un4Var.x.a(un4Var.w, false);
        setTextColor(a);
        if (d7c.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        int q1 = d7c.q1(f, a);
        Paint paint = this.s;
        paint.setColor(q1);
        RectF rectF = cn.P;
        rectF.set((getWidth() - getDrawable().c()) - cn.O(9.32f), (getHeight() - cn.O(14.66f)) / 2.0f, getWidth(), (cn.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}

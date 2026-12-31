package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class qh4 extends xo {
    public final Paint s;
    public final rh4 w;

    public qh4(rh4 rh4Var, Context context) {
        super(context, false, true, true);
        this.w = rh4Var;
        this.s = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        rh4 rh4Var = this.w;
        int a = rh4Var.x.a(rh4Var.w, false);
        setTextColor(a);
        if (ave.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        int q1 = ave.q1(f, a);
        Paint paint = this.s;
        paint.setColor(q1);
        RectF rectF = pm.P;
        rectF.set((getWidth() - getDrawable().c()) - pm.O(9.32f), (getHeight() - pm.O(14.66f)) / 2.0f, getWidth(), (pm.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class qm4 extends ko {
    public final Paint s;
    public final rm4 w;

    public qm4(rm4 rm4Var, Context context) {
        super(context, false, true, true);
        this.w = rm4Var;
        this.s = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        rm4 rm4Var = this.w;
        int a = rm4Var.x.a(rm4Var.w, false);
        setTextColor(a);
        if (j6c.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        int p1 = j6c.p1(f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = cm.P;
        rectF.set((getWidth() - getDrawable().c()) - cm.O(9.32f), (getHeight() - cm.O(14.66f)) / 2.0f, getWidth(), (cm.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}

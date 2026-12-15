package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class aj4 extends jo {
    public final Paint s;
    public final bj4 w;

    public aj4(bj4 bj4Var, Context context) {
        super(context, false, true, true);
        this.w = bj4Var;
        this.s = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        bj4 bj4Var = this.w;
        int a = bj4Var.x.a(bj4Var.w, false);
        setTextColor(a);
        if (cyb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        int p1 = cyb.p1(f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = bm.P;
        rectF.set((getWidth() - getDrawable().c()) - bm.O(9.32f), (getHeight() - bm.O(14.66f)) / 2.0f, getWidth(), (bm.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}

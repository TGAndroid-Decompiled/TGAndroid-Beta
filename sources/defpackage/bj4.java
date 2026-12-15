package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class bj4 extends jo {
    public final Paint s;
    public final cj4 w;

    public bj4(cj4 cj4Var, Context context) {
        super(context, false, true, true);
        this.w = cj4Var;
        this.s = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        cj4 cj4Var = this.w;
        int a = cj4Var.x.a(cj4Var.w, false);
        setTextColor(a);
        if (gyb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        int p1 = gyb.p1(f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = bm.P;
        rectF.set((getWidth() - getDrawable().c()) - bm.O(9.32f), (getHeight() - bm.O(14.66f)) / 2.0f, getWidth(), (bm.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}

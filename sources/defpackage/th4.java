package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class th4 extends un {
    public final Paint s;
    public final uh4 w;

    public th4(uh4 uh4Var, Context context) {
        super(context, false, true, true);
        this.w = uh4Var;
        this.s = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        uh4 uh4Var = this.w;
        int a = uh4Var.x.a(uh4Var.w, false);
        setTextColor(a);
        if (wtb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        int p1 = wtb.p1(f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = ol.P;
        rectF.set((getWidth() - getDrawable().c()) - ol.O(9.32f), (getHeight() - ol.O(14.66f)) / 2.0f, getWidth(), (ol.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}

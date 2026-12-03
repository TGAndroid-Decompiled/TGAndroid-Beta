package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class uh4 extends vn {
    public final Paint s;
    public final vh4 w;

    public uh4(vh4 vh4Var, Context context) {
        super(context, false, true, true);
        this.w = vh4Var;
        this.s = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        vh4 vh4Var = this.w;
        int a = vh4Var.x.a(vh4Var.w, false);
        setTextColor(a);
        if (wtb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        int p1 = wtb.p1(f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = pl.P;
        rectF.set((getWidth() - getDrawable().c()) - pl.O(9.32f), (getHeight() - pl.O(14.66f)) / 2.0f, getWidth(), (pl.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}

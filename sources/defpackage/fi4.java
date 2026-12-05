package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class fi4 extends vn {
    public final Paint s;
    public final gi4 w;

    public fi4(gi4 gi4Var, Context context) {
        super(context, false, true, true);
        this.w = gi4Var;
        this.s = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        gi4 gi4Var = this.w;
        int a = gi4Var.x.a(gi4Var.w, false);
        setTextColor(a);
        if (lvb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        int p1 = lvb.p1(f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = pl.P;
        rectF.set((getWidth() - getDrawable().c()) - pl.O(9.32f), (getHeight() - pl.O(14.66f)) / 2.0f, getWidth(), (pl.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}

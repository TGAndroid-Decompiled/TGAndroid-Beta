package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class eg4 extends in {
    public final Paint s;
    public final fg4 w;

    public eg4(fg4 fg4Var, Context context) {
        super(context, false, true, true);
        this.w = fg4Var;
        this.s = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        fg4 fg4Var = this.w;
        int a = fg4Var.x.a(fg4Var.w, false);
        setTextColor(a);
        if (xrb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        int p1 = xrb.p1(f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = hl.P;
        rectF.set((getWidth() - getDrawable().c()) - hl.O(9.32f), (getHeight() - hl.O(14.66f)) / 2.0f, getWidth(), (hl.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}

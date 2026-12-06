package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class ji4 extends ao {
    public final Paint s;
    public final ki4 w;

    public ji4(ki4 ki4Var, Context context) {
        super(context, false, true, true);
        this.w = ki4Var;
        this.s = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        ki4 ki4Var = this.w;
        int a = ki4Var.x.a(ki4Var.w, false);
        setTextColor(a);
        if (svb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        int r1 = svb.r1(f, a);
        Paint paint = this.s;
        paint.setColor(r1);
        RectF rectF = ul.P;
        rectF.set((getWidth() - getDrawable().c()) - ul.O(9.32f), (getHeight() - ul.O(14.66f)) / 2.0f, getWidth(), (ul.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, ul.M(4.0f), ul.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}

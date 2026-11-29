package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class fg4 extends jo {
    public final Paint s;
    public final gg4 w;

    public fg4(gg4 gg4Var, Context context) {
        super(context, false, true, true);
        this.w = gg4Var;
        this.s = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        gg4 gg4Var = this.w;
        int a = gg4Var.x.a(gg4Var.w, false);
        setTextColor(a);
        if (brb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        int p1 = brb.p1(f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = hm.P;
        rectF.set((getWidth() - getDrawable().c()) - hm.N(9.32f), (getHeight() - hm.N(14.66f)) / 2.0f, getWidth(), (hm.N(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, hm.L(4.0f), hm.L(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}

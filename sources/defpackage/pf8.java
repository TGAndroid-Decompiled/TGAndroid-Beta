package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
public final class pf8 extends l97 {
    public final tg8 c0;

    public pf8(tg8 tg8Var, Context context, long j, e eVar, y73 y73Var) {
        super(context, j, 0L, eVar, y73Var);
        this.c0 = tg8Var;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        tg8 tg8Var = this.c0;
        qq qqVar = tg8Var.t1;
        qqVar.l(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = nm.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) qqVar.a);
        canvas.drawRoundRect(rectF, f, f, tg8Var.R1);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, tg8Var.f0.c("paintDivider"));
        }
    }
}

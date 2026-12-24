package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
public final class fm8 extends mf7 {
    public final jn8 c0;

    public fm8(jn8 jn8Var, Context context, long j, e eVar, cb3 cb3Var) {
        super(context, j, 0L, eVar, cb3Var);
        this.c0 = jn8Var;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        jn8 jn8Var = this.c0;
        fr frVar = jn8Var.t1;
        frVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = cn.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) frVar.a);
        canvas.drawRoundRect(rectF, f, f, jn8Var.R1);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, jn8Var.f0.c("paintDivider"));
        }
    }
}

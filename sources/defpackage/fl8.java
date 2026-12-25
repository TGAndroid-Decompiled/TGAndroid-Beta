package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
public final class fl8 extends xe7 {
    public final jm8 c0;

    public fl8(jm8 jm8Var, Context context, long j, e eVar, ab3 ab3Var) {
        super(context, j, 0L, eVar, ab3Var);
        this.c0 = jm8Var;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        jm8 jm8Var = this.c0;
        fr frVar = jm8Var.t1;
        frVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = cn.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) frVar.a);
        canvas.drawRoundRect(rectF, f, f, jm8Var.R1);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, jm8Var.f0.c("paintDivider"));
        }
    }
}

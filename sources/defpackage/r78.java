package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
public final class r78 extends z37 {
    public final x88 W;

    public r78(x88 x88Var, Context context, long j, e eVar, f73 f73Var) {
        super(context, j, 0L, eVar, f73Var);
        this.W = x88Var;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        x88 x88Var = this.W;
        eq eqVar = x88Var.F1;
        eqVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = hm.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) eqVar.a);
        canvas.drawRoundRect(rectF, f, f, x88Var.d2);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, x88Var.r0.d("paintDivider"));
        }
    }
}

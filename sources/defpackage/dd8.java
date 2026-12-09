package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
public final class dd8 extends u77 {
    public final ie8 W;

    public dd8(ie8 ie8Var, Context context, long j, e eVar, g83 g83Var) {
        super(context, j, 0L, eVar, g83Var);
        this.W = ie8Var;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        ie8 ie8Var = this.W;
        dq dqVar = ie8Var.p1;
        dqVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = bm.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) dqVar.a);
        canvas.drawRoundRect(rectF, f, f, ie8Var.N1);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, ie8Var.b0.e("paintDivider"));
        }
    }
}

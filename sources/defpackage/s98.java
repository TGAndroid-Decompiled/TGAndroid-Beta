package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
public final class s98 extends f57 {
    public final ya8 W;

    public s98(ya8 ya8Var, Context context, long j, e eVar, d73 d73Var) {
        super(context, j, 0L, eVar, d73Var);
        this.W = ya8Var;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        ya8 ya8Var = this.W;
        dp dpVar = ya8Var.F1;
        dpVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = gl.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) dpVar.a);
        canvas.drawRoundRect(rectF, f, f, ya8Var.d2);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, ya8Var.r0.e("paintDivider"));
        }
    }
}

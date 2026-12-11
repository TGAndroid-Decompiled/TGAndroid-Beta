package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
public final class uc8 extends i77 {
    public final zd8 W;

    public uc8(zd8 zd8Var, Context context, long j, e eVar, e83 e83Var) {
        super(context, j, 0L, eVar, e83Var);
        this.W = zd8Var;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        zd8 zd8Var = this.W;
        dq dqVar = zd8Var.p1;
        dqVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = am.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) dqVar.a);
        canvas.drawRoundRect(rectF, f, f, zd8Var.N1);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, zd8Var.b0.e("paintDivider"));
        }
    }
}

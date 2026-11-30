package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
public final class o88 extends h47 {
    public final t98 W;

    public o88(t98 t98Var, Context context, long j, e eVar, j63 j63Var) {
        super(context, j, 0L, eVar, j63Var);
        this.W = t98Var;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        t98 t98Var = this.W;
        ep epVar = t98Var.F1;
        epVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = hl.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) epVar.a);
        canvas.drawRoundRect(rectF, f, f, t98Var.d2);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, t98Var.r0.d("paintDivider"));
        }
    }
}

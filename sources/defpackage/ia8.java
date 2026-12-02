package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
public final class ia8 extends z57 {
    public final ob8 W;

    public ia8(ob8 ob8Var, Context context, long j, e eVar, w73 w73Var) {
        super(context, j, 0L, eVar, w73Var);
        this.W = ob8Var;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        ob8 ob8Var = this.W;
        qp qpVar = ob8Var.J1;
        qpVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = ol.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) qpVar.a);
        canvas.drawRoundRect(rectF, f, f, ob8Var.h2);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, ob8Var.v0.e("paintDivider"));
        }
    }
}

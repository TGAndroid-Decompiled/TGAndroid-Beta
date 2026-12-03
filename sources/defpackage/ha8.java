package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
public final class ha8 extends y57 {
    public final nb8 W;

    public ha8(nb8 nb8Var, Context context, long j, e eVar, w73 w73Var) {
        super(context, j, 0L, eVar, w73Var);
        this.W = nb8Var;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        nb8 nb8Var = this.W;
        qp qpVar = nb8Var.J1;
        qpVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = ol.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) qpVar.a);
        canvas.drawRoundRect(rectF, f, f, nb8Var.h2);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, nb8Var.v0.e("paintDivider"));
        }
    }
}

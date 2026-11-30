package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
public final class h78 extends f37 {
    public final m88 W;

    public h78(m88 m88Var, Context context, long j, e eVar, g63 g63Var) {
        super(context, j, 0L, eVar, g63Var);
        this.W = m88Var;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        m88 m88Var = this.W;
        ep epVar = m88Var.z1;
        epVar.i(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = gl.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) epVar.a);
        canvas.drawRoundRect(rectF, f, f, m88Var.X1);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, m88Var.l0.d("paintDivider"));
        }
    }
}

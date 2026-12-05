package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
public final class rb8 extends k67 {
    public final wc8 W;

    public rb8(wc8 wc8Var, Context context, long j, e eVar, w73 w73Var) {
        super(context, j, 0L, eVar, w73Var);
        this.W = wc8Var;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        wc8 wc8Var = this.W;
        rp rpVar = wc8Var.J1;
        rpVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = pl.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) rpVar.a);
        canvas.drawRoundRect(rectF, f, f, wc8Var.h2);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, wc8Var.v0.e("paintDivider"));
        }
    }
}

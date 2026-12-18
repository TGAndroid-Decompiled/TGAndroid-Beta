package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
public final class tk8 extends zd7 {
    public final xl8 c0;

    public tk8(xl8 xl8Var, Context context, long j, e eVar, y93 y93Var) {
        super(context, j, 0L, eVar, y93Var);
        this.c0 = xl8Var;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        xl8 xl8Var = this.c0;
        fq fqVar = xl8Var.t1;
        fqVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = cm.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) fqVar.a);
        canvas.drawRoundRect(rectF, f, f, xl8Var.R1);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, xl8Var.f0.c("paintDivider"));
        }
    }
}

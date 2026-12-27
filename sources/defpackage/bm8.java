package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
public final class bm8 extends df7 {
    public final fn8 c0;

    public bm8(fn8 fn8Var, Context context, long j, e eVar, ua3 ua3Var) {
        super(context, j, 0L, eVar, ua3Var);
        this.c0 = fn8Var;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        fn8 fn8Var = this.c0;
        dr drVar = fn8Var.t1;
        drVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = an.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) drVar.a);
        canvas.drawRoundRect(rectF, f, f, fn8Var.R1);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, fn8Var.f0.c("paintDivider"));
        }
    }
}

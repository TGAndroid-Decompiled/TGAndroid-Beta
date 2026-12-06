package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class ms8 extends bt8 {
    public final ns8 O;

    public ms8(ns8 ns8Var, Context context) {
        super(context);
        this.O = ns8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        os8 os8Var = this.O.d;
        TextView textView = this.r;
        if (textView.getVisibility() == 0) {
            RectF rectF = ul.P;
            rectF.set(textView.getLeft(), textView.getTop(), textView.getRight(), textView.getBottom());
            os8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, os8Var.n.P);
            canvas.drawRoundRect(rectF, ul.M(6.0f), ul.M(6.0f), os8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}

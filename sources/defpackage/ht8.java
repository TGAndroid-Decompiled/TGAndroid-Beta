package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class ht8 extends xt8 {
    public final it8 O;

    public ht8(it8 it8Var, Context context) {
        super(context);
        this.O = it8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        jt8 jt8Var = this.O.d;
        TextView textView = this.r;
        if (textView.getVisibility() == 0) {
            RectF rectF = am.P;
            rectF.set(textView.getLeft(), textView.getTop(), textView.getRight(), textView.getBottom());
            jt8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, jt8Var.n.P);
            canvas.drawRoundRect(rectF, am.M(6.0f), am.M(6.0f), jt8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}

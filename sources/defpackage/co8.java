package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class co8 extends ro8 {
    public final do8 O;

    public co8(do8 do8Var, Context context) {
        super(context);
        this.O = do8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        eo8 eo8Var = this.O.d;
        TextView textView = this.r;
        if (textView.getVisibility() == 0) {
            RectF rectF = hm.P;
            rectF.set(textView.getLeft(), textView.getTop(), textView.getRight(), textView.getBottom());
            eo8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, eo8Var.n.P);
            canvas.drawRoundRect(rectF, hm.L(6.0f), hm.L(6.0f), eo8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}

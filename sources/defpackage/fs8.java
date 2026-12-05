package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class fs8 extends us8 {
    public final gs8 O;

    public fs8(gs8 gs8Var, Context context) {
        super(context);
        this.O = gs8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        hs8 hs8Var = this.O.d;
        TextView textView = this.r;
        if (textView.getVisibility() == 0) {
            RectF rectF = pl.P;
            rectF.set(textView.getLeft(), textView.getTop(), textView.getRight(), textView.getBottom());
            hs8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, hs8Var.n.P);
            canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), hs8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class ku8 extends av8 {
    public final lu8 O;

    public ku8(lu8 lu8Var, Context context) {
        super(context);
        this.O = lu8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        mu8 mu8Var = this.O.d;
        TextView textView = this.r;
        if (textView.getVisibility() == 0) {
            RectF rectF = bm.P;
            rectF.set(textView.getLeft(), textView.getTop(), textView.getRight(), textView.getBottom());
            mu8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, mu8Var.n.P);
            canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), mu8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}

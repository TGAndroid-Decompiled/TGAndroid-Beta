package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class cp8 extends rp8 {
    public final dp8 O;

    public cp8(dp8 dp8Var, Context context) {
        super(context);
        this.O = dp8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ep8 ep8Var = this.O.d;
        TextView textView = this.r;
        if (textView.getVisibility() == 0) {
            RectF rectF = hl.P;
            rectF.set(textView.getLeft(), textView.getTop(), textView.getRight(), textView.getBottom());
            ep8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, ep8Var.n.P);
            canvas.drawRoundRect(rectF, hl.M(6.0f), hl.M(6.0f), ep8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class rt8 extends hu8 {
    public final st8 O;

    public rt8(st8 st8Var, Context context) {
        super(context);
        this.O = st8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        tt8 tt8Var = this.O.d;
        TextView textView = this.r;
        if (textView.getVisibility() == 0) {
            RectF rectF = bm.P;
            rectF.set(textView.getLeft(), textView.getTop(), textView.getRight(), textView.getBottom());
            tt8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, tt8Var.n.P);
            canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), tt8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class hu8 extends xu8 {
    public final iu8 O;

    public hu8(iu8 iu8Var, Context context) {
        super(context);
        this.O = iu8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ju8 ju8Var = this.O.d;
        TextView textView = this.r;
        if (textView.getVisibility() == 0) {
            RectF rectF = bm.P;
            rectF.set(textView.getLeft(), textView.getTop(), textView.getRight(), textView.getBottom());
            ju8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, ju8Var.n.P);
            canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), ju8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}

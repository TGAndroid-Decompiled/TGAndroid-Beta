package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class fw8 extends uw8 {
    public final gw8 O;

    public fw8(gw8 gw8Var, Context context) {
        super(context);
        this.O = gw8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        hw8 hw8Var = this.O.d;
        TextView textView = this.r;
        if (textView.getVisibility() == 0) {
            RectF rectF = bm.P;
            rectF.set(textView.getLeft(), textView.getTop(), textView.getRight(), textView.getBottom());
            hw8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, hw8Var.n.P);
            canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), hw8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}

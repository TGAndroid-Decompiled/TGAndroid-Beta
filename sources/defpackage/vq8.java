package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class vq8 extends kr8 {
    public final wq8 O;

    public vq8(wq8 wq8Var, Context context) {
        super(context);
        this.O = wq8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        xq8 xq8Var = this.O.d;
        TextView textView = this.r;
        if (textView.getVisibility() == 0) {
            RectF rectF = ol.P;
            rectF.set(textView.getLeft(), textView.getTop(), textView.getRight(), textView.getBottom());
            xq8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, xq8Var.n.P);
            canvas.drawRoundRect(rectF, ol.M(6.0f), ol.M(6.0f), xq8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}

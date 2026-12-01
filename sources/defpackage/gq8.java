package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class gq8 extends vq8 {
    public final hq8 O;

    public gq8(hq8 hq8Var, Context context) {
        super(context);
        this.O = hq8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        iq8 iq8Var = this.O.d;
        TextView textView = this.r;
        if (textView.getVisibility() == 0) {
            RectF rectF = gl.P;
            rectF.set(textView.getLeft(), textView.getTop(), textView.getRight(), textView.getBottom());
            iq8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, iq8Var.n.P);
            canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), iq8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}

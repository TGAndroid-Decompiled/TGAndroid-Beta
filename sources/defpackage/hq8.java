package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class hq8 extends wq8 {
    public final iq8 O;

    public hq8(iq8 iq8Var, Context context) {
        super(context);
        this.O = iq8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        jq8 jq8Var = this.O.d;
        TextView textView = this.r;
        if (textView.getVisibility() == 0) {
            RectF rectF = gl.P;
            rectF.set(textView.getLeft(), textView.getTop(), textView.getRight(), textView.getBottom());
            jq8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, jq8Var.n.P);
            canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), jq8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}

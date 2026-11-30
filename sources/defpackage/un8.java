package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class un8 extends jo8 {
    public final vn8 O;

    public un8(vn8 vn8Var, Context context) {
        super(context);
        this.O = vn8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        wn8 wn8Var = this.O.d;
        TextView textView = this.r;
        if (textView.getVisibility() == 0) {
            RectF rectF = gl.P;
            rectF.set(textView.getLeft(), textView.getTop(), textView.getRight(), textView.getBottom());
            wn8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, wn8Var.n.P);
            canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), wn8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}

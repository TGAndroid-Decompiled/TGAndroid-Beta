package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class dq8 extends sq8 {
    public final eq8 O;

    public dq8(eq8 eq8Var, Context context) {
        super(context);
        this.O = eq8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        fq8 fq8Var = this.O.d;
        TextView textView = this.r;
        if (textView.getVisibility() == 0) {
            RectF rectF = gl.P;
            rectF.set(textView.getLeft(), textView.getTop(), textView.getRight(), textView.getBottom());
            fq8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, fq8Var.n.P);
            canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), fq8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}

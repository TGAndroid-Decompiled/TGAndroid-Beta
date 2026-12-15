package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class nu8 extends dv8 {
    public final ou8 O;

    public nu8(ou8 ou8Var, Context context) {
        super(context);
        this.O = ou8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        pu8 pu8Var = this.O.d;
        TextView textView = this.r;
        if (textView.getVisibility() == 0) {
            RectF rectF = bm.P;
            rectF.set(textView.getLeft(), textView.getTop(), textView.getRight(), textView.getBottom());
            pu8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, pu8Var.n.P);
            canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), pu8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}

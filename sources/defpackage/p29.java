package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class p29 extends e39 {
    public final q29 R;

    public p29(q29 q29Var, Context context) {
        super(context);
        this.R = q29Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        r29 r29Var = this.R.d;
        TextView textView = this.r;
        if (textView.getVisibility() == 0) {
            RectF rectF = an.P;
            rectF.set(textView.getLeft(), textView.getTop(), textView.getRight(), textView.getBottom());
            r29Var.n.r0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, r29Var.n.S);
            canvas.drawRoundRect(rectF, an.M(6.0f), an.M(6.0f), r29Var.n.r0.f);
        }
        super.dispatchDraw(canvas);
    }
}

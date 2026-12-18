package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class g19 extends v19 {
    public final h19 R;

    public g19(h19 h19Var, Context context) {
        super(context);
        this.R = h19Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        i19 i19Var = this.R.d;
        TextView textView = this.r;
        if (textView.getVisibility() == 0) {
            RectF rectF = cm.P;
            rectF.set(textView.getLeft(), textView.getTop(), textView.getRight(), textView.getBottom());
            i19Var.n.r0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, i19Var.n.S);
            canvas.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), i19Var.n.r0.f);
        }
        super.dispatchDraw(canvas);
    }
}

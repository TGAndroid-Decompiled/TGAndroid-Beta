package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class t19 extends i29 {
    public final u19 R;

    public t19(u19 u19Var, Context context) {
        super(context);
        this.R = u19Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        v19 v19Var = this.R.d;
        TextView textView = this.r;
        if (textView.getVisibility() == 0) {
            RectF rectF = cn.P;
            rectF.set(textView.getLeft(), textView.getTop(), textView.getRight(), textView.getBottom());
            v19Var.n.r0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, v19Var.n.S);
            canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), v19Var.n.r0.f);
        }
        super.dispatchDraw(canvas);
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class t29 extends i39 {
    public final u29 R;

    public t29(u29 u29Var, Context context) {
        super(context);
        this.R = u29Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        v29 v29Var = this.R.d;
        TextView textView = this.r;
        if (textView.getVisibility() == 0) {
            RectF rectF = cn.P;
            rectF.set(textView.getLeft(), textView.getTop(), textView.getRight(), textView.getBottom());
            v29Var.n.r0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, v29Var.n.S);
            canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), v29Var.n.r0.f);
        }
        super.dispatchDraw(canvas);
    }
}

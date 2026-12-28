package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class eu8 extends ru8 {
    public final m82 R;

    public eu8(m82 m82Var, Context context) {
        super(context);
        this.R = m82Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        fu8 fu8Var = (fu8) this.R.e;
        TextView textView = this.r;
        if (textView.getVisibility() == 0) {
            RectF rectF = nm.P;
            rectF.set(textView.getLeft(), textView.getTop(), textView.getRight(), textView.getBottom());
            fu8Var.n.r0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, fu8Var.n.S);
            canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), fu8Var.n.r0.f);
        }
        super.dispatchDraw(canvas);
    }
}

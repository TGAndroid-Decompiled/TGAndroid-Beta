package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class ct1 extends xk8 {
    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof qd2) {
                qd2 qd2Var = (qd2) viewGroup;
                RectF rectF = ul.P;
                rectF.set(f2, (int) Math.max(f4, f3), qd2Var.getMeasuredWidth() + f2, (int) Math.min(f5, qd2Var.getMeasuredHeight() + f3));
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + qd2Var.getPaddingTop());
                qd2Var.bc = true;
                qd2Var.i1(canvas);
                if (qd2Var.G3() && qd2Var.getCurrentMessagesGroup() == null) {
                    qd2Var.z1(1.0f, canvas, false);
                }
                qd2Var.bc = false;
                canvas.restore();
            }
        }
    }
}

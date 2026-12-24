package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class tu1 extends cv8 {
    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof eg2) {
                eg2 eg2Var = (eg2) viewGroup;
                RectF rectF = cn.P;
                rectF.set(f2, (int) Math.max(f4, f3), eg2Var.getMeasuredWidth() + f2, (int) Math.min(f5, eg2Var.getMeasuredHeight() + f3));
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + eg2Var.getPaddingTop());
                eg2Var.lc = true;
                eg2Var.k1(canvas);
                if (eg2Var.Y3() && eg2Var.getCurrentMessagesGroup() == null) {
                    eg2Var.B1(1.0f, canvas, false);
                }
                eg2Var.lc = false;
                canvas.restore();
            }
        }
    }
}

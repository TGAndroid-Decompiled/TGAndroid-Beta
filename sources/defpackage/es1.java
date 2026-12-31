package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class es1 extends mj8 {
    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof hc2) {
                hc2 hc2Var = (hc2) viewGroup;
                RectF rectF = pm.P;
                rectF.set(f2, (int) Math.max(f4, f3), hc2Var.getMeasuredWidth() + f2, (int) Math.min(f5, hc2Var.getMeasuredHeight() + f3));
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + hc2Var.getPaddingTop());
                hc2Var.zc = true;
                hc2Var.l1(canvas);
                if (hc2Var.c4() && hc2Var.getCurrentMessagesGroup() == null) {
                    hc2Var.D1(1.0f, canvas, false);
                }
                hc2Var.zc = false;
                canvas.restore();
            }
        }
    }
}

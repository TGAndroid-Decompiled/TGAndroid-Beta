package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class ru1 extends cu8 {
    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof dg2) {
                dg2 dg2Var = (dg2) viewGroup;
                RectF rectF = cn.P;
                rectF.set(f2, (int) Math.max(f4, f3), dg2Var.getMeasuredWidth() + f2, (int) Math.min(f5, dg2Var.getMeasuredHeight() + f3));
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + dg2Var.getPaddingTop());
                dg2Var.lc = true;
                dg2Var.k1(canvas);
                if (dg2Var.Y3() && dg2Var.getCurrentMessagesGroup() == null) {
                    dg2Var.B1(1.0f, canvas, false);
                }
                dg2Var.lc = false;
                canvas.restore();
            }
        }
    }
}

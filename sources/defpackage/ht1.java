package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class ht1 extends em8 {
    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof vd2) {
                vd2 vd2Var = (vd2) viewGroup;
                RectF rectF = bm.P;
                rectF.set(f2, (int) Math.max(f4, f3), vd2Var.getMeasuredWidth() + f2, (int) Math.min(f5, vd2Var.getMeasuredHeight() + f3));
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + vd2Var.getPaddingTop());
                vd2Var.bc = true;
                vd2Var.i1(canvas);
                if (vd2Var.G3() && vd2Var.getCurrentMessagesGroup() == null) {
                    vd2Var.z1(1.0f, canvas, false);
                }
                vd2Var.bc = false;
                canvas.restore();
            }
        }
    }
}

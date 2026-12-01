package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class js1 extends si8 {
    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof yc2) {
                yc2 yc2Var = (yc2) viewGroup;
                RectF rectF = gl.P;
                rectF.set(f2, (int) Math.max(f4, f3), yc2Var.getMeasuredWidth() + f2, (int) Math.min(f5, yc2Var.getMeasuredHeight() + f3));
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + yc2Var.getPaddingTop());
                yc2Var.Zb = true;
                yc2Var.j1(canvas);
                if (yc2Var.I3() && yc2Var.getCurrentMessagesGroup() == null) {
                    yc2Var.A1(1.0f, canvas, false);
                }
                yc2Var.Zb = false;
                canvas.restore();
            }
        }
    }
}

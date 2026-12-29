package defpackage;

import android.graphics.Canvas;
public final class h99 extends ch9 {
    public r03 i3;
    public v99 j3;

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        if (this.j3 != null) {
            canvas2 = canvas;
            i = canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        } else {
            canvas2 = canvas;
            i = -1;
        }
        r03 r03Var = this.i3;
        if (r03Var != null) {
            r03Var.accept(canvas2);
        }
        super.dispatchDraw(canvas2);
        v99 v99Var = this.j3;
        if (v99Var != null) {
            v99Var.accept(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}

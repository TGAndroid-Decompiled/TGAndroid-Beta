package defpackage;

import android.graphics.Canvas;
public final class h49 extends mc9 {
    public r03 f3;
    public w49 g3;

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        if (this.g3 != null) {
            canvas2 = canvas;
            i = canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        } else {
            canvas2 = canvas;
            i = -1;
        }
        r03 r03Var = this.f3;
        if (r03Var != null) {
            r03Var.accept(canvas2);
        }
        super.dispatchDraw(canvas2);
        w49 w49Var = this.g3;
        if (w49Var != null) {
            w49Var.accept(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}

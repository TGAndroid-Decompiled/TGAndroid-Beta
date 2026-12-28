package defpackage;

import android.graphics.Canvas;
public final class n79 extends kf9 {
    public p03 i3;
    public a89 j3;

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
        p03 p03Var = this.i3;
        if (p03Var != null) {
            p03Var.accept(canvas2);
        }
        super.dispatchDraw(canvas2);
        a89 a89Var = this.j3;
        if (a89Var != null) {
            a89Var.accept(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}

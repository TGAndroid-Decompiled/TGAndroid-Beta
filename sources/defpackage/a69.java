package defpackage;

import android.graphics.Canvas;
public final class a69 extends ce9 {
    public w03 g3;
    public o69 h3;

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        if (this.h3 != null) {
            canvas2 = canvas;
            i = canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        } else {
            canvas2 = canvas;
            i = -1;
        }
        w03 w03Var = this.g3;
        if (w03Var != null) {
            w03Var.accept(canvas2);
        }
        super.dispatchDraw(canvas2);
        o69 o69Var = this.h3;
        if (o69Var != null) {
            o69Var.accept(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}

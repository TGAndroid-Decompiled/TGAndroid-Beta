package defpackage;

import android.graphics.Canvas;
public final class h79 extends hf9 {
    public b13 g3;
    public u79 h3;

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
        b13 b13Var = this.g3;
        if (b13Var != null) {
            b13Var.accept(canvas2);
        }
        super.dispatchDraw(canvas2);
        u79 u79Var = this.h3;
        if (u79Var != null) {
            u79Var.accept(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}

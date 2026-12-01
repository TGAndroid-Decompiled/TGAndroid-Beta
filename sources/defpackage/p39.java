package defpackage;

import android.graphics.Canvas;
public final class p39 extends tb9 {
    public yz2 f3;
    public c49 g3;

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
        yz2 yz2Var = this.f3;
        if (yz2Var != null) {
            yz2Var.accept(canvas2);
        }
        super.dispatchDraw(canvas2);
        c49 c49Var = this.g3;
        if (c49Var != null) {
            c49Var.accept(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}

package defpackage;

import android.graphics.Canvas;
public final class m39 extends qb9 {
    public yz2 f3;
    public z39 g3;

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
        z39 z39Var = this.g3;
        if (z39Var != null) {
            z39Var.accept(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}

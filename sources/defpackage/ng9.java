package defpackage;

import android.graphics.Canvas;
public final class ng9 extends oo9 {
    public k33 i3;
    public bh9 j3;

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
        k33 k33Var = this.i3;
        if (k33Var != null) {
            k33Var.accept(canvas2);
        }
        super.dispatchDraw(canvas2);
        bh9 bh9Var = this.j3;
        if (bh9Var != null) {
            bh9Var.accept(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}

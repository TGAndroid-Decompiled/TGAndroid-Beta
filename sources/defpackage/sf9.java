package defpackage;

import android.graphics.Canvas;
public final class sf9 extends un9 {
    public q33 i3;
    public fg9 j3;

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
        q33 q33Var = this.i3;
        if (q33Var != null) {
            q33Var.accept(canvas2);
        }
        super.dispatchDraw(canvas2);
        fg9 fg9Var = this.j3;
        if (fg9Var != null) {
            fg9Var.accept(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}

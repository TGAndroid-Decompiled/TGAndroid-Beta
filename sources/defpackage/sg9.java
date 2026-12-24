package defpackage;

import android.graphics.Canvas;
public final class sg9 extends uo9 {
    public s33 i3;
    public gh9 j3;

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
        s33 s33Var = this.i3;
        if (s33Var != null) {
            s33Var.accept(canvas2);
        }
        super.dispatchDraw(canvas2);
        gh9 gh9Var = this.j3;
        if (gh9Var != null) {
            gh9Var.accept(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}

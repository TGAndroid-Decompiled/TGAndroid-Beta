package defpackage;

import android.graphics.Canvas;
public final class f19 extends l99 {
    public ez2 f3;
    public s19 g3;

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
        ez2 ez2Var = this.f3;
        if (ez2Var != null) {
            ez2Var.accept(canvas2);
        }
        super.dispatchDraw(canvas2);
        s19 s19Var = this.g3;
        if (s19Var != null) {
            s19Var.accept(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}

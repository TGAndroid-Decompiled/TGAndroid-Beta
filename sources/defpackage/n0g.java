package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class n0g extends FrameLayout {
    public final q0g a;

    public n0g(q0g q0gVar, Context context) {
        super(context);
        this.a = q0gVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        g3g g3gVar = this.a.j;
        g3gVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (g3gVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

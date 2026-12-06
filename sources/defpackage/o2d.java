package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class o2d extends FrameLayout {
    public final q2d a;

    public o2d(q2d q2dVar, Context context) {
        super(context);
        this.a = q2dVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        g2d g2dVar = this.a.j;
        g2dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (g2dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

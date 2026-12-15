package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class d2d extends FrameLayout {
    public final g2d a;

    public d2d(g2d g2dVar, Context context) {
        super(context);
        this.a = g2dVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        z4d z4dVar = this.a.j;
        z4dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (z4dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

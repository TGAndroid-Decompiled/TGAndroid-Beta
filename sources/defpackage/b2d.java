package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class b2d extends FrameLayout {
    public final e2d a;

    public b2d(e2d e2dVar, Context context) {
        super(context);
        this.a = e2dVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        x4d x4dVar = this.a.j;
        x4dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (x4dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

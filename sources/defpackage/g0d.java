package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class g0d extends FrameLayout {
    public final j0d a;

    public g0d(j0d j0dVar, Context context) {
        super(context);
        this.a = j0dVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        c3d c3dVar = this.a.j;
        c3dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (c3dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

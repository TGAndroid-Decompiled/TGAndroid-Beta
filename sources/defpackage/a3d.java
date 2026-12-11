package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class a3d extends FrameLayout {
    public final c3d a;

    public a3d(c3d c3dVar, Context context) {
        super(context);
        this.a = c3dVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        r2d r2dVar = this.a.j;
        r2dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (r2dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

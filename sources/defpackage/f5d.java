package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class f5d extends FrameLayout {
    public final h5d a;

    public f5d(h5d h5dVar, Context context) {
        super(context);
        this.a = h5dVar;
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

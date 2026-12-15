package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class h5d extends FrameLayout {
    public final j5d a;

    public h5d(j5d j5dVar, Context context) {
        super(context);
        this.a = j5dVar;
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

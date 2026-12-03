package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class t0d extends FrameLayout {
    public final v0d a;

    public t0d(v0d v0dVar, Context context) {
        super(context);
        this.a = v0dVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        l0d l0dVar = this.a.j;
        l0dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (l0dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

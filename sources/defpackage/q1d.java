package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class q1d extends FrameLayout {
    public final t1d a;

    public q1d(t1d t1dVar, Context context) {
        super(context);
        this.a = t1dVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        l4d l4dVar = this.a.j;
        l4dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (l4dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

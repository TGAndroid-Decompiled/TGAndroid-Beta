package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class u0d extends FrameLayout {
    public final w0d a;

    public u0d(w0d w0dVar, Context context) {
        super(context);
        this.a = w0dVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        m0d m0dVar = this.a.j;
        m0dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (m0dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

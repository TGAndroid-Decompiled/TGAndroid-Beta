package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class t4d extends FrameLayout {
    public final v4d a;

    public t4d(v4d v4dVar, Context context) {
        super(context);
        this.a = v4dVar;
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

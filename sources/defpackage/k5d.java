package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class k5d extends FrameLayout {
    public final n5d a;

    public k5d(n5d n5dVar, Context context) {
        super(context);
        this.a = n5dVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        g8d g8dVar = this.a.j;
        g8dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (g8dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

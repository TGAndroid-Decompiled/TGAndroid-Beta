package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class o8d extends FrameLayout {
    public final q8d a;

    public o8d(q8d q8dVar, Context context) {
        super(context);
        this.a = q8dVar;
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

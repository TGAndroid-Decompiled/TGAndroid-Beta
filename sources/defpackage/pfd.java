package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class pfd extends FrameLayout {
    public final rfd a;

    public pfd(rfd rfdVar, Context context) {
        super(context);
        this.a = rfdVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        hfd hfdVar = this.a.j;
        hfdVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (hfdVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

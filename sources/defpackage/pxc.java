package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class pxc extends FrameLayout {
    public final sxc a;

    public pxc(sxc sxcVar, Context context) {
        super(context);
        this.a = sxcVar;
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

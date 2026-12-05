package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class h2d extends FrameLayout {
    public final j2d a;

    public h2d(j2d j2dVar, Context context) {
        super(context);
        this.a = j2dVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        z1d z1dVar = this.a.j;
        z1dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (z1dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

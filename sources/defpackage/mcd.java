package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class mcd extends FrameLayout {
    public final pcd a;

    public mcd(pcd pcdVar, Context context) {
        super(context);
        this.a = pcdVar;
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

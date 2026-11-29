package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class puc extends FrameLayout {
    public final suc a;

    public puc(suc sucVar, Context context) {
        super(context);
        this.a = sucVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        lxc lxcVar = this.a.j;
        lxcVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (lxcVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

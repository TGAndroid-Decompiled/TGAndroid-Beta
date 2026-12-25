package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class vgd extends FrameLayout {
    public final xgd a;

    public vgd(xgd xgdVar, Context context) {
        super(context);
        this.a = xgdVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        mgd mgdVar = this.a.j;
        mgdVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (mgdVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

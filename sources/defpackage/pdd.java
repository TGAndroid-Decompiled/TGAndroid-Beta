package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class pdd extends FrameLayout {
    public final sdd a;

    public pdd(sdd sddVar, Context context) {
        super(context);
        this.a = sddVar;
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

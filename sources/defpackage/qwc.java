package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class qwc extends FrameLayout {
    public final twc a;

    public qwc(twc twcVar, Context context) {
        super(context);
        this.a = twcVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        mzc mzcVar = this.a.j;
        mzcVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (mzcVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

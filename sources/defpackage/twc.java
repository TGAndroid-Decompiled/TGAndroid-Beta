package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class twc extends FrameLayout {
    public final wwc a;

    public twc(wwc wwcVar, Context context) {
        super(context);
        this.a = wwcVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        pzc pzcVar = this.a.j;
        pzcVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (pzcVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

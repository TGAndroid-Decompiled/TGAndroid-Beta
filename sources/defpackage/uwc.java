package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class uwc extends FrameLayout {
    public final xwc a;

    public uwc(xwc xwcVar, Context context) {
        super(context);
        this.a = xwcVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        rzc rzcVar = this.a.j;
        rzcVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (rzcVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

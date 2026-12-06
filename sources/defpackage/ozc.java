package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class ozc extends FrameLayout {
    public final rzc a;

    public ozc(rzc rzcVar, Context context) {
        super(context);
        this.a = rzcVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        g2d g2dVar = this.a.j;
        g2dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (g2dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

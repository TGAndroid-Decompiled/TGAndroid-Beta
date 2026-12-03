package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class qxc extends FrameLayout {
    public final txc a;

    public qxc(txc txcVar, Context context) {
        super(context);
        this.a = txcVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        m0d m0dVar = this.a.j;
        m0dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (m0dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

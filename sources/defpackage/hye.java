package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class hye extends FrameLayout {
    public final kye a;

    public hye(kye kyeVar, Context context) {
        super(context);
        this.a = kyeVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        e1f e1fVar = this.a.j;
        e1fVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (e1fVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

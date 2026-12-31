package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class o3g extends FrameLayout {
    public final q3g a;

    public o3g(q3g q3gVar, Context context) {
        super(context);
        this.a = q3gVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        g3g g3gVar = this.a.j;
        g3gVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (g3gVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

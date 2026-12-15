package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class d5d extends FrameLayout {
    public final f5d a;

    public d5d(f5d f5dVar, Context context) {
        super(context);
        this.a = f5dVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        v4d v4dVar = this.a.j;
        v4dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (v4dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

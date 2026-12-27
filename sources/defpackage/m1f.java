package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class m1f extends FrameLayout {
    public final o1f a;

    public m1f(o1f o1fVar, Context context) {
        super(context);
        this.a = o1fVar;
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

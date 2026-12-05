package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class hzc extends FrameLayout {
    public final kzc a;

    public hzc(kzc kzcVar, Context context) {
        super(context);
        this.a = kzcVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        z1d z1dVar = this.a.j;
        z1dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (z1dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

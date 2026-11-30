package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class jxc extends FrameLayout {
    public final lxc a;

    public jxc(lxc lxcVar, Context context) {
        super(context);
        this.a = lxcVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        bxc bxcVar = this.a.j;
        bxcVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (bxcVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

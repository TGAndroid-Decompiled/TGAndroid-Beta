package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class txc extends FrameLayout {
    public final vxc a;

    public txc(vxc vxcVar, Context context) {
        super(context);
        this.a = vxcVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        lxc lxcVar = this.a.j;
        lxcVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (lxcVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

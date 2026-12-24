package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class eid extends FrameLayout {
    public final gid a;

    public eid(gid gidVar, Context context) {
        super(context);
        this.a = gidVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        vhd vhdVar = this.a.j;
        vhdVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (vhdVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

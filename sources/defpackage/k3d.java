package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class k3d extends FrameLayout {
    public final m3d a;

    public k3d(m3d m3dVar, Context context) {
        super(context);
        this.a = m3dVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        c3d c3dVar = this.a.j;
        c3dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (c3dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

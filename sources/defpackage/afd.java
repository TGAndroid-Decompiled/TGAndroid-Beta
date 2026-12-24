package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class afd extends FrameLayout {
    public final dfd a;

    public afd(dfd dfdVar, Context context) {
        super(context);
        this.a = dfdVar;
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

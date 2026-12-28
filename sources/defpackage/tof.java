package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class tof extends FrameLayout {
    public final wof a;

    public tof(wof wofVar, Context context) {
        super(context);
        this.a = wofVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        prf prfVar = this.a.j;
        prfVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (prfVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

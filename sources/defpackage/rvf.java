package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class rvf extends FrameLayout {
    public final tvf a;

    public rvf(tvf tvfVar, Context context) {
        super(context);
        this.a = tvfVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        ivf ivfVar = this.a.j;
        ivfVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (ivfVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

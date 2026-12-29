package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class nsf extends FrameLayout {
    public final qsf a;

    public nsf(qsf qsfVar, Context context) {
        super(context);
        this.a = qsfVar;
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

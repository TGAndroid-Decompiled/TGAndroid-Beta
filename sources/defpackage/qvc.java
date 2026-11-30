package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class qvc extends FrameLayout {
    public final tvc a;

    public qvc(tvc tvcVar, Context context) {
        super(context);
        this.a = tvcVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        myc mycVar = this.a.j;
        mycVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (mycVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}

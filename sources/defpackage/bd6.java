package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class bd6 extends sva {
    public final rxb O0;
    public final ad6 P0;
    public ed6 Q0;

    public bd6(Context context, rxb rxbVar) {
        super(context);
        this.P0 = new ad6(this);
        this.O0 = rxbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getLayoutX(), getLayoutY());
        if (this.P0.g(canvas)) {
            invalidate();
        }
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd6.onTouchEvent(android.view.MotionEvent):boolean");
    }
}

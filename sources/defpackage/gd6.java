package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class gd6 extends yva {
    public final cyb O0;
    public final fd6 P0;
    public jd6 Q0;

    public gd6(Context context, cyb cybVar) {
        super(context);
        this.P0 = new fd6(this);
        this.O0 = cybVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gd6.onTouchEvent(android.view.MotionEvent):boolean");
    }
}

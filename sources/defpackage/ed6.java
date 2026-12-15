package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class ed6 extends wva {
    public final ayb O0;
    public final dd6 P0;
    public hd6 Q0;

    public ed6(Context context, ayb aybVar) {
        super(context);
        this.P0 = new dd6(this);
        this.O0 = aybVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed6.onTouchEvent(android.view.MotionEvent):boolean");
    }
}

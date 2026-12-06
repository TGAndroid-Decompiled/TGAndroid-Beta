package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class bb6 extends tta {
    public final nvb O0;
    public final ab6 P0;
    public eb6 Q0;

    public bb6(Context context, nvb nvbVar) {
        super(context);
        this.P0 = new ab6(this);
        this.O0 = nvbVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bb6.onTouchEvent(android.view.MotionEvent):boolean");
    }
}

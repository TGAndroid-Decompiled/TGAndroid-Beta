package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class rj6 extends q4b {
    public final z6c R0;
    public final qj6 S0;
    public uj6 T0;

    public rj6(Context context, z6c z6cVar) {
        super(context);
        this.S0 = new qj6(this);
        this.R0 = z6cVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getLayoutX(), getLayoutY());
        if (this.S0.g(canvas)) {
            invalidate();
        }
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj6.onTouchEvent(android.view.MotionEvent):boolean");
    }
}

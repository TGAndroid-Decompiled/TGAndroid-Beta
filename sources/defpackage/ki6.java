package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class ki6 extends t3b {
    public final f6c R0;
    public final ji6 S0;
    public ni6 T0;

    public ki6(Context context, f6c f6cVar) {
        super(context);
        this.S0 = new ji6(this);
        this.R0 = f6cVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki6.onTouchEvent(android.view.MotionEvent):boolean");
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class sd6 extends xxa {
    public final k0c O0;
    public final rd6 P0;
    public vd6 Q0;

    public sd6(Context context, k0c k0cVar) {
        super(context);
        this.P0 = new rd6(this);
        this.O0 = k0cVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd6.onTouchEvent(android.view.MotionEvent):boolean");
    }
}

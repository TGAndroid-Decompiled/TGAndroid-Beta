package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class tj6 extends p5b {
    public final h8c R0;
    public final sj6 S0;
    public wj6 T0;

    public tj6(Context context, h8c h8cVar) {
        super(context);
        this.S0 = new sj6(this);
        this.R0 = h8cVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tj6.onTouchEvent(android.view.MotionEvent):boolean");
    }
}

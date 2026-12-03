package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class ka6 extends tra {
    public final rtb N0;
    public final ja6 O0;
    public na6 P0;

    public ka6(Context context, rtb rtbVar) {
        super(context);
        this.O0 = new ja6(this);
        this.N0 = rtbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getLayoutX(), getLayoutY());
        if (this.O0.g(canvas)) {
            invalidate();
        }
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ka6.onTouchEvent(android.view.MotionEvent):boolean");
    }
}

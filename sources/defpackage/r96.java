package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class r96 extends dra {
    public final ysb N0;
    public final q96 O0;
    public u96 P0;

    public r96(Context context, ysb ysbVar) {
        super(context);
        this.O0 = new q96(this);
        this.N0 = ysbVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r96.onTouchEvent(android.view.MotionEvent):boolean");
    }
}

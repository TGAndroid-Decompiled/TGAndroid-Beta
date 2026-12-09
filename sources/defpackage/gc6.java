package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class gc6 extends qua {
    public final iwb O0;
    public final fc6 P0;
    public jc6 Q0;

    public gc6(Context context, iwb iwbVar) {
        super(context);
        this.P0 = new fc6(this);
        this.O0 = iwbVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc6.onTouchEvent(android.view.MotionEvent):boolean");
    }
}

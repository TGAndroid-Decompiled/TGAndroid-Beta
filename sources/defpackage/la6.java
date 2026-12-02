package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class la6 extends ura {
    public final stb N0;
    public final ka6 O0;
    public oa6 P0;

    public la6(Context context, stb stbVar) {
        super(context);
        this.O0 = new ka6(this);
        this.N0 = stbVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la6.onTouchEvent(android.view.MotionEvent):boolean");
    }
}

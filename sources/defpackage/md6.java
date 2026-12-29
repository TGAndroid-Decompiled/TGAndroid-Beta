package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class md6 extends bwa {
    public final ule R0;
    public final ld6 S0;
    public pd6 T0;

    public md6(Context context, ule uleVar) {
        super(context);
        this.S0 = new ld6(this);
        this.R0 = uleVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.md6.onTouchEvent(android.view.MotionEvent):boolean");
    }
}

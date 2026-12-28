package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class id6 extends hua {
    public final wie R0;
    public final hd6 S0;
    public ld6 T0;

    public id6(Context context, wie wieVar) {
        super(context);
        this.S0 = new hd6(this);
        this.R0 = wieVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.id6.onTouchEvent(android.view.MotionEvent):boolean");
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class nj6 extends i5b {
    public final krd R0;
    public final mj6 S0;
    public qj6 T0;

    public nj6(Context context, krd krdVar) {
        super(context);
        this.S0 = new mj6(this);
        this.R0 = krdVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nj6.onTouchEvent(android.view.MotionEvent):boolean");
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class t86 extends xpa {
    public final trb N0;
    public final s86 O0;
    public w86 P0;

    public t86(Context context, trb trbVar) {
        super(context);
        this.O0 = new s86(this);
        this.N0 = trbVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t86.onTouchEvent(android.view.MotionEvent):boolean");
    }
}

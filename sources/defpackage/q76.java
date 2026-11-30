package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class q76 extends qoa {
    public final kqb N0;
    public final p76 O0;
    public t76 P0;

    public q76(Context context, kqb kqbVar) {
        super(context);
        this.O0 = new p76(this);
        this.N0 = kqbVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q76.onTouchEvent(android.view.MotionEvent):boolean");
    }
}

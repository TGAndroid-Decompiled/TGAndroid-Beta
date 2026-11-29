package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class l86 extends yoa {
    public final wqb N0;
    public final k86 O0;
    public o86 P0;

    public l86(Context context, wqb wqbVar) {
        super(context);
        this.O0 = new k86(this);
        this.N0 = wqbVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l86.onTouchEvent(android.view.MotionEvent):boolean");
    }
}

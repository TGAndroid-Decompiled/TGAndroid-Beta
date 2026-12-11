package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class fc6 extends kua {
    public final ewb O0;
    public final ec6 P0;
    public ic6 Q0;

    public fc6(Context context, ewb ewbVar) {
        super(context);
        this.P0 = new ec6(this);
        this.O0 = ewbVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc6.onTouchEvent(android.view.MotionEvent):boolean");
    }
}

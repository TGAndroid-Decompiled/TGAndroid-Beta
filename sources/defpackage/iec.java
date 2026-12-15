package defpackage;

import android.graphics.Canvas;
public final class iec extends nza {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        rza.a(canvas, getLayout());
        canvas.restore();
    }
}

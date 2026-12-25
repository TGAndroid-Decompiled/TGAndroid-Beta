package defpackage;

import android.graphics.Canvas;
public final class vnc extends f8b {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        j8b.a(canvas, getLayout());
        canvas.restore();
    }
}

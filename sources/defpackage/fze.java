package defpackage;

import android.graphics.Canvas;
public final class fze extends vxa {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        zxa.a(canvas, getLayout());
        canvas.restore();
    }
}

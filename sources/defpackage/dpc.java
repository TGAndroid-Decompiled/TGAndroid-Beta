package defpackage;

import android.graphics.Canvas;
public final class dpc extends e9b {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        i9b.a(canvas, getLayout());
        canvas.restore();
    }
}

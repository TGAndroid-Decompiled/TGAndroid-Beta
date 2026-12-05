package defpackage;

import android.graphics.Canvas;
public final class kbc extends ywa {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        cxa.a(canvas, getLayout());
        canvas.restore();
    }
}

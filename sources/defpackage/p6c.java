package defpackage;

import android.graphics.Canvas;
public final class p6c extends fsa {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        jsa.a(canvas, getLayout());
        canvas.restore();
    }
}

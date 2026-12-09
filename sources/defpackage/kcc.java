package defpackage;

import android.graphics.Canvas;
public final class kcc extends dya {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        hya.a(canvas, getLayout());
        canvas.restore();
    }
}

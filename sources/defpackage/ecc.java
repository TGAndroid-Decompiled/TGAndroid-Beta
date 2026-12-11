package defpackage;

import android.graphics.Canvas;
public final class ecc extends xxa {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        bya.a(canvas, getLayout());
        canvas.restore();
    }
}

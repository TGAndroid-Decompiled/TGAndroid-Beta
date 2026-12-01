package defpackage;

import android.graphics.Canvas;
public final class d9c extends sua {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        wua.a(canvas, getLayout());
        canvas.restore();
    }
}

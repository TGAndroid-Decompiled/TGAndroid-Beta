package defpackage;

import android.graphics.Canvas;
public final class i8e extends x8b {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        b9b.a(canvas, getLayout());
        canvas.restore();
    }
}

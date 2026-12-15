package defpackage;

import android.graphics.Canvas;
public final class gec extends lza {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        pza.a(canvas, getLayout());
        canvas.restore();
    }
}

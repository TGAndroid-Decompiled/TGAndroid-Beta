package defpackage;

import android.graphics.Canvas;
public final class qbc extends hxa {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        lxa.a(canvas, getLayout());
        canvas.restore();
    }
}

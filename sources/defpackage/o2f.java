package defpackage;

import android.graphics.Canvas;
public final class o2f extends qza {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        uza.a(canvas, getLayout());
        canvas.restore();
    }
}

package defpackage;

import android.graphics.Canvas;
public final class b9c extends rua {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        vua.a(canvas, getLayout());
        canvas.restore();
    }
}

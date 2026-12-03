package defpackage;

import android.graphics.Canvas;
public final class v9c extends kva {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        ova.a(canvas, getLayout());
        canvas.restore();
    }
}

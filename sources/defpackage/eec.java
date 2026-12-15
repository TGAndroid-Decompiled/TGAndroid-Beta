package defpackage;

import android.graphics.Canvas;
public final class eec extends kza {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        oza.a(canvas, getLayout());
        canvas.restore();
    }
}

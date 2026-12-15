package defpackage;

import android.graphics.Canvas;
public final class clc extends pm {
    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, bm.M(1.0f));
        super.draw(canvas);
        canvas.restore();
    }
}

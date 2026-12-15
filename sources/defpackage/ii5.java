package defpackage;

import android.graphics.Canvas;
public final class ii5 extends pm {
    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(bm.M(-2.0f), bm.M(0.0f));
        super.draw(canvas);
        canvas.restore();
    }
}

package defpackage;

import android.graphics.Canvas;
public final class gi3 extends cm {
    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(ol.M(-2.0f), ol.M(1.0f));
        super.draw(canvas);
        canvas.restore();
    }
}

package defpackage;

import android.graphics.Canvas;
public final class sf5 extends cm {
    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(ol.M(-2.0f), ol.M(0.0f));
        super.draw(canvas);
        canvas.restore();
    }
}

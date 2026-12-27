package defpackage;

import android.graphics.Canvas;
public final class hfe extends on {
    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, an.M(1.0f));
        super.draw(canvas);
        canvas.restore();
    }
}

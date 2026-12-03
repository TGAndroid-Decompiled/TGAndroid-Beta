package defpackage;

import android.graphics.Canvas;
public final class tgc extends dm {
    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, pl.M(1.0f));
        super.draw(canvas);
        canvas.restore();
    }
}

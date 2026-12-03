package defpackage;

import android.graphics.Canvas;
public final class tf5 extends dm {
    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(pl.M(-2.0f), pl.M(0.0f));
        super.draw(canvas);
        canvas.restore();
    }
}

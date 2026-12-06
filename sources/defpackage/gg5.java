package defpackage;

import android.graphics.Canvas;
public final class gg5 extends im {
    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(ul.M(-2.0f), ul.M(0.0f));
        super.draw(canvas);
        canvas.restore();
    }
}

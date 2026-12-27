package defpackage;

import android.graphics.Canvas;
public final class ep3 extends on {
    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(an.M(-2.0f), an.M(1.0f));
        super.draw(canvas);
        canvas.restore();
    }
}
